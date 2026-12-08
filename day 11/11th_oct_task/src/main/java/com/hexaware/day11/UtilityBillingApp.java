package com.hexaware.day11;
import java.util.Scanner;
public class UtilityBillingApp {
 enum Category{DOMESTIC,COMMERCIAL,INDUSTRIAL}
 static double energy(int u){if(u<0)throw new IllegalArgumentException("Negative units");int n=u;double v=0;int x=Math.min(n,100);v+=x*1.5;n-=x;x=Math.min(n,100);v+=x*2.5;n-=x;x=Math.min(n,200);v+=x*4;n-=x;return v+n*6;}
 static double fixed(Category c){return switch(c){case DOMESTIC->50;case COMMERCIAL->150;case INDUSTRIAL->500;};}
 static double bill(int u,Category c,boolean late,boolean online){double sub=energy(u)+fixed(c);double sur=sub+(late?sub*.05:0);return sur-(online?sur*.02:0);}
 public static void main(String[] args){int[] tests={100,101,200,201,400,401};for(int u:tests)System.out.printf("%d units = Rs. %.2f%n",u,bill(u,Category.DOMESTIC,false,false));
 for(int m=1;m<=12;m++){int units=80+m*12;System.out.printf("Month %02d: %d units Rs. %.2f%n",m,units,bill(units,Category.DOMESTIC,m==12,true));}
 int wrong=5/2;double right=5/2.0;int overflow=Integer.MAX_VALUE+1;long safe=(long)Integer.MAX_VALUE+1;int trunc=(int)19.99;
 System.out.printf("Casting: 5/2=%d, 5/2.0=%.1f, int overflow=%d, safe long=%d, (int)19.99=%d%n",wrong,right,overflow,safe,trunc);
 // Precedence: subtotal + (late ? subtotal*0.05 : 0) is grouped intentionally.
 try(Scanner sc=new Scanner(System.in)){int reading;do{System.out.print("Meter units (0 to stop): ");if(!sc.hasNextInt()){sc.next();reading=-1;continue;}reading=sc.nextInt();if(reading>0)System.out.printf("Bill Rs. %.2f%n",bill(reading,Category.DOMESTIC,false,false));}while(reading!=0);}}
}