# Test strategy note

- Manual testing is useful for exploratory workflows, usability, visual checks and scenarios that are difficult to automate.
- Automated unit tests give fast repeatable regression feedback for deterministic business rules; integration tests verify database/payment boundaries.
- Performance testing belongs at service/system level after correctness and representative workload are established. Measure latency percentiles, throughput, resource use and error rate; do not infer performance from unit-test coverage.
- JUnit lifecycle: `@BeforeEach` and `@AfterEach` run around every test; `@BeforeAll` and `@AfterAll` run once per test class (static by default) and suit expensive shared setup/cleanup.
