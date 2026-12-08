# 11th October Task — Day 11 (JDK 25 LTS)
Three independent applications: Loan Eligibility Engine, Utility Billing Calculator and Insurance Premium Bands.
Requires JDK 25; no external dependencies.
Compile (PowerShell, from project root):
`javac -d out (Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object FullName)`
Run:
`java -cp out com.hexaware.day11.LoanEligibilityApp`
`java -cp out com.hexaware.day11.UtilityBillingApp`
`java -cp out com.hexaware.day11.InsurancePremiumApp`
Billing accepts meter readings until 0 is entered.
Assumptions: EMI/income ceiling 40%, credit cut-offs 650/750/800, approval cap 3; sample utility rates 1.50/2.50/4.00/6.00 and fixed charges 50/150/500; insurance rates are illustrative because the assignment does not prescribe a rate card. Update these assumptions if your trainer provides exact values.
