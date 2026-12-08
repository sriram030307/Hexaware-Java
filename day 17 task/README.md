# Day 17 Task – Threads, Virtual Threads and JDBC

Three Maven-ready examples based on the assignment: Order Service Persistence Layer, Bank Transfer Service with Concurrency, and Learner Progress Service.

## Prerequisites
- JDK 21+ (virtual threads are a final feature in Java 21)
- Maven 3.9+
- MySQL 8+
- Configure DB credentials with environment variables `DB_URL`, `DB_USER`, `DB_PASSWORD`. Never commit secrets.

## Build
`mvn clean package`

## Database setup
Run `sql/day17_schema.sql` in MySQL. It creates the sample tables, view and stored procedures.

## Run
- `com.hexaware.day17.order.OrderDemo`
- `com.hexaware.day17.bank.BankDemo`
- `com.hexaware.day17.learner.LearnerDemo`

Use `mvn exec:java -Dexec.mainClass="fully.qualified.ClassName"` or run the class from your IDE.

## Notes
Each concurrent task obtains its own JDBC connection from `ConnectionFactory`; JDBC connections are not shared between concurrent tasks. The examples use try-with-resources and parameterized SQL. The virtual-thread comparison is an experiment, not a benchmark guarantee: record elapsed time and process memory on your machine. The project uses a small fixed-size connection pool dependency (HikariCP) so concurrency is bounded by pool capacity.

The SQL injection demo deliberately shows the unsafe concatenated `Statement` only with a read-only demonstration query; production code must use `PreparedStatement`.
