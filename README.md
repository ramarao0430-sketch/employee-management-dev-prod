# Employee Management API – AWS ECS Dev/Prod Assignment

Java 17 / Spring Boot 3.3.5 REST API with separate Dev and Prod profiles, MySQL persistence, nested employee address data, Docker support, and a starter CodeBuild buildspec.

> The ten employee records are fictional sample data for demonstrating Dev and Prod deployment. Do not use them as real employee data.

## 1. Employee response model

Each employee contains `id`, `name`, `department`, `salary`, `managerName`, `phoneNumber`, nested `address` (`street`, `city`, `state`, `pinCode`), and `environment` (`DEV` or `PROD`).

The `environment` property is annotated with JPA `@Transient`, so it is returned in API JSON but is not stored as a database column. `EmployeeService` sets it from `app.environment` in the active Spring profile.

## 2. Dev and Prod initialization

### Dev
- Seed code: `src/main/java/com/example/employeemanagement/config/DataInitializer.java`.
- Runs only under the `dev` profile.
- Inserts ten fictional employees only when the table is empty.
- `spring.sql.init.mode=never` prevents `data.sql` from running in Dev.
- Hibernate uses `spring.jpa.hibernate.ddl-auto=update` for local assignment development.
- `app.environment=DEV` appears in every employee response.

### Prod
- `src/main/resources/schema.sql` creates the initial `employees` table if it does not exist.
- `src/main/resources/data.sql` inserts the same ten fictional employees.
- Fixed IDs and `INSERT IGNORE` avoid duplicate primary keys and do not overwrite existing rows with those IDs on normal restarts.
- Hibernate uses `spring.jpa.hibernate.ddl-auto=validate`; it validates rather than modifies the schema.
- `app.environment=PROD` appears in every employee response.
- Supply DB credentials through environment variables or AWS Secrets Manager. Never commit credentials.

For an actual production system, versioned Flyway migrations are preferable for ongoing schema changes. The SQL files here provide the assignment's initial Prod bootstrap and seed data.

## 3. Configuration

### `application.properties`
Common application name, port, active profile selection, and Actuator endpoint configuration.

### `application-dev.properties`
For IntelliJ/local MySQL, set:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_dev?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

The Dev profile uses `app.environment=DEV`, Hibernate update mode, SQL logging, and disables SQL script initialization.

### `application-prod.properties`
The Prod profile expects environment variables:

```text
SPRING_PROFILES_ACTIVE=prod
DB_URL=jdbc:mysql://<private-rds-endpoint>:3306/employee_prod
DB_USERNAME=<database-user>
DB_PASSWORD=<secret-from-aws-secrets-manager>
```

It configures `app.environment=PROD`, SQL schema/data initialization, and Hibernate validation. Use a separate Prod database; do not point Prod at the Dev database.

## 4. Run Dev locally with Docker Compose

Requirements: Docker Desktop with Docker Compose.

```bash
docker compose up --build
```

Compose starts MySQL and the Spring Boot app using the `dev` profile.

- Employees: http://localhost:8080/api/employees
- Health: http://localhost:8080/api/health
- Actuator health: http://localhost:8080/actuator/health

Stop containers:

```bash
docker compose down
```

Remove the local MySQL volume (this permanently deletes local Dev database contents):

```bash
docker compose down -v
```

## 5. Run Dev from IntelliJ

1. Create the database: `CREATE DATABASE employee_dev;`
2. Set the correct MySQL username/password in `application-dev.properties`, or supply `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables.
3. Run `EmployeeManagementApplication` with the `dev` profile (the default).
4. Check `GET http://localhost:8080/api/employees`. Each record should include `"environment":"DEV"`.

## 6. Run Prod locally for assignment validation

Use a separate disposable database, for example `employee_prod`. PowerShell example:

```powershell
$env:SPRING_PROFILES_ACTIVE="prod"
$env:DB_URL="jdbc:mysql://localhost:3306/employee_prod?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:DB_USERNAME="YOUR_MYSQL_USERNAME"
$env:DB_PASSWORD="YOUR_MYSQL_PASSWORD"
mvn spring-boot:run
```

Check `GET http://localhost:8080/api/employees`. Each record should include `"environment":"PROD"` and the Prod SQL bootstrap should insert the ten initial sample rows. Test against a disposable assignment database first.

## 7. REST API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/employees` | List employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| GET | `/api/employees/department/{department}` | Filter by department |
| POST | `/api/employees` | Create employee |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| GET | `/api/health` | Application health |

Example POST body (do not supply `id` or `environment`; the database/profile supplies them):

```json
{
  "name": "Nisha Rao",
  "department": "Engineering",
  "salary": 80000.00,
  "managerName": "Priya Reddy",
  "phoneNumber": "9876501020",
  "address": {
    "street": "10 Jubilee Hills",
    "city": "Hyderabad",
    "state": "Telangana",
    "pinCode": "500033"
  }
}
```

## 8. Build and test

The automated test profile uses an in-memory H2 database, so tests do not require a local MySQL server.

```bash
mvn clean test
mvn clean package
docker build -t employee-management:dev .
```

## 9. AWS CodeBuild starter

`buildspec.yml` runs the Maven tests, builds a Docker image, tags it with the Git commit SHA (or the CodeBuild build number), pushes both the commit tag and `latest` to ECR, and creates `imagedefinitions.json` for an ECS CodePipeline deploy action. Configure CodeBuild privileged mode and these environment variables:

- `AWS_DEFAULT_REGION`: AWS region, for example `ap-southeast-2`.
- `ECR_URI`: full ECR repository URI, for example `123456789012.dkr.ecr.ap-southeast-2.amazonaws.com/employee-management-api`.

The buildspec derives the registry hostname from `ECR_URI` for the Docker login step. Grant the CodeBuild role least-privilege ECR permissions. The ECS task definition container name and CodePipeline ECS deploy action container name must both be `employee-api`.

## 10. Screenshot checklist

1. Dev `/api/employees` response showing ten employees and `environment=DEV`.
2. Dev MySQL employee table with ten seed rows.
3. Prod `/api/employees` response showing ten employees and `environment=PROD`.
4. Prod MySQL employee table with ten seed rows.
5. ECS Dev/Prod services and task definitions.
6. ALB target health across two Availability Zones.
7. ECS Service Auto Scaling policy and scaling activity.
8. Git-triggered successful CodePipeline deployment.
9. ECR image tags and image scan results.
10. CloudWatch dashboard, alarms, SNS email and Logs Insights query.
11. CloudFormation change set and successful stack update.

## 11. Automated test profile

`src/test/resources/application-test.properties` configures an in-memory H2 database. The integration tests run with the `test` profile and verify the health and employee-list endpoints. This avoids requiring a developer MySQL instance just to run `mvn clean test`.

## 12. Production hardening still required

This is an assignment starter, not a fully hardened production application. Before real-user exposure, add authentication/authorization, restrict CORS to approved origins, use Secrets Manager and least-privilege IAM, terminate HTTPS at the ALB, keep ECS tasks and RDS in private subnets, introduce Flyway migrations for future schema changes, add pagination, protect employee phone/address data, and add integration and rollback tests.
