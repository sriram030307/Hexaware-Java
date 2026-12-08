# Pull request review checklist

1. Naming: classes/methods/variables communicate intent and follow conventions.
2. Logic: happy path, boundary cases, null/invalid input and business rules are correct.
3. Error handling: exceptions are meaningful; no swallowed errors or sensitive data in logs.
4. Tests: unit tests cover new behavior and regression cases; failures are reproducible.
5. Readability: small cohesive methods, no duplication, clear comments, no dead code.
6. Security: validate inputs, avoid hard-coded credentials, parameterize SQL, least privilege.
7. Operational safety: configuration, migrations and rollback behavior are considered.

Example review comments:
- “Could this variable be renamed to `refundedAmount` to clarify its unit?”
- “What happens if the refund amount exceeds the captured payment?”
- “Please handle the gateway timeout separately from a declined payment.”
- “Can we add a test for a zero-value refund?”
- “This method mixes validation and persistence; consider extracting the validation rule.”
