# Day 18 Task – Testing Fundamentals, JUnit 5 and Mockito

Maven project covering loan-rule regression tests, Mockito-isolated booking service tests, and reproduction/fix of double-discount defect.

## Run
`mvn clean test`
`mvn jacoco:report`
Coverage HTML: `target/site/jacoco/index.html`

JUnit 5 and Mockito are configured in `pom.xml`. Tests are tagged `smoke` and `regression`; one intentionally disabled test documents why it is disabled. JaCoCo is configured with a 90% line coverage check for the application package; coverage is not proof of correctness and does not measure all behavioral combinations.

The assignment refers to Day 11 loan rules but does not attach the Day 11 implementation. This package provides a clear, self-contained sample rules service (age, income, EMI ratio, credit score, employment, existing debt) so the test suite can run independently. Adjust thresholds to match the exact Day 11 rules if your earlier implementation differs.
