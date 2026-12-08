package com.hexaware.day11;
import java.util.List;
public class LoanEligibilityApp {
 record Applicant(String name,int age,double income,double emi,int score,String job,int loans){}
 record Offer(String product,double rate){}
 static Offer offer(int score){return switch(score){
 case int s when s>=800 && s<=900 -> new Offer("Premium",8.25);
 case int s when s>=750 -> new Offer("Preferred",9.10);
 case int s when s>=650 -> new Offer("Standard",10.75);
 case int s when s>=550 -> new Offer("Secured",12.50);
 default -> new Offer("No offer",0);};}
 static String decide(Applicant a){
 if(a.age()<0||a.income()<=0||a.emi()<0||a.score()<300||a.score()>900||a.loans()<0)return "INVALID";
 if(a.age()<21||a.age()>60)return "REJECT";
 if(a.emi()/a.income()>.40)return "REJECT";
 if(a.score()<650)return "REJECT";
 if(!a.job().equalsIgnoreCase("SALARIED")&&!a.job().equalsIgnoreCase("SELF_EMPLOYED"))return "REJECT";
 if(a.loans()>=3)return "REJECT"; return "APPROVE";}
 public static void main(String[] args){
 var list=List.of(new Applicant("Asha",29,70000,18000,820,"SALARIED",1),new Applicant("Bala",19,50000,5000,780,"SALARIED",0),new Applicant("Charan",42,90000,45000,760,"SALARIED",1),new Applicant("Divya",35,60000,10000,680,"SELF_EMPLOYED",2),new Applicant("Eshan",31,0,0,720,"SALARIED",0),new Applicant("Farah",50,80000,15000,610,"SALARIED",0),new Applicant("Gokul",61,95000,12000,850,"SALARIED",0),new Applicant("Hema",27,65000,9000,740,"CONTRACT",0),new Applicant("Irfan",39,75000,12000,790,"SALARIED",3),new Applicant("Jaya",33,82000,14000,770,"SALARIED",1));
 int approved=0,limit=3; System.out.printf("%-10s %-8s %-10s %-8s %-10s%n","NAME","AGE","INCOME","SCORE","DECISION");
 for(var a:list){if(a.name().isBlank())continue;if(approved>=limit){System.out.println("Daily approval limit reached");break;}
 String d=decide(a);if(d.equals("APPROVE"))approved++;System.out.printf("%-10s %-8d %-10.0f %-8d %-10s%n",a.name(),a.age(),a.income(),a.score(),d);}
 System.out.println("Edge tests: zero income, negative age, score 901 => INVALID.");}
}