package com.hexaware.day11;
import java.util.List;
public class InsurancePremiumApp {
 record Applicant(String name,int age,double height,double weight,boolean smoker,int term){}
 record Quote(String bmiBand,double loading,double base,double premium,boolean eligible){}
 static Quote quote(Applicant a){if(a.age()<18||a.age()>70||a.height()<=0||a.weight()<=0||a.term()<=0)return new Quote("INVALID",0,0,0,false);
 double bmi=a.weight()/(a.height()*a.height());String band;double load;
 if(bmi<18.5){band="Underweight";load=.05;}else if(bmi<25){band="Normal";load=0;}else if(bmi<30){band="Overweight";load=.10;}else{band="Obese";load=.20;}
 if(a.smoker())load+=.25;
 double base=switch(a){case Applicant x when x.age()<=30&&x.term()<=10->8000;case Applicant x when x.age()<=30->10500;case Applicant x when x.age()<=45&&x.term()<=10->12000;case Applicant x when x.age()<=45->15500;case Applicant x when x.age()<=60->21000;default->30000;};
 boolean ok=a.age()<=65&&bmi<40;return new Quote(band,load,base,base*(1+load),ok);}
 public static void main(String[] args){var people=List.of(new Applicant("Asha",24,1.62,54,false,10),new Applicant("Bala",32,1.75,82,true,15),new Applicant("Charan",41,1.70,74,false,10),new Applicant("Divya",29,1.60,78,false,20),new Applicant("Eshan",52,1.72,91,true,15),new Applicant("Farah",38,1.68,60,false,5),new Applicant("Gokul",67,1.73,105,false,10),new Applicant("Hema",45,1.65,68,false,20));
 batch: for(var a:people){var q=quote(a);System.out.printf("%s BMI=%s loading=%.1f%% base=%.2f final=%.2f eligible=%s%n",a.name(),q.bmiBand(),q.loading()*100,q.base(),q.premium(),q.eligible());if(!q.eligible()){System.out.println("Batch stopped at "+a.name());break batch;}}
 System.out.println("Stack: local variables/references; Heap: Applicant and List objects. Unreachable heap objects become eligible for GC; timing is JVM-controlled.");}
}