package com.hexaware.day18.loan;
public class LoanRules {
 public LoanDecision evaluate(Applicant a) {
  if(a==null)throw new IllegalArgumentException("Applicant is required");
  if(a.age()<21||a.age()>60)throw new IllegalArgumentException("Age must be 21-60");
  if(a.monthlyIncome()<=0||a.emi()<0||a.existingLoans()<0)throw new IllegalArgumentException("Invalid financial input");
  if(!a.employed())return new LoanDecision(false,"Employment requirement not met");
  if(a.creditScore()<300||a.creditScore()>900)throw new IllegalArgumentException("Credit score must be 300-900");
  if(a.creditScore()<650)return new LoanDecision(false,"Credit score below 650");
  if(a.emi()/a.monthlyIncome()>0.40)return new LoanDecision(false,"EMI-to-income ratio exceeds 40%");
  if(a.existingLoans()>=3)return new LoanDecision(false,"Too many existing loans");
  return new LoanDecision(true,"Eligible");
 }
 public String creditBand(int score) {
  if(score<300||score>900)throw new IllegalArgumentException("Invalid score");
  if(score<650)return "LOW"; if(score<750)return "MEDIUM"; return "HIGH";
 }
}
