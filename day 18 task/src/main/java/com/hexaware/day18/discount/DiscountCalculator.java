package com.hexaware.day18.discount;
public class DiscountCalculator {
 public double finalPrice(double price,double couponPercent,double loyaltyPercent) {
  if(price<0||couponPercent<0||loyaltyPercent<0||couponPercent>100||loyaltyPercent>100)throw new IllegalArgumentException("Invalid discount input");
  // Fixed defect: combine discounts, then apply the cap exactly once.
  double combined=Math.min(30.0,couponPercent+loyaltyPercent);
  return price*(1.0-combined/100.0);
 }
}
