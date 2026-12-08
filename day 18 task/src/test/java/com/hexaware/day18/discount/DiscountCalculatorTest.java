package com.hexaware.day18.discount;
import org.junit.jupiter.api.*;import static org.junit.jupiter.api.Assertions.*;
class DiscountCalculatorTest {
 private DiscountCalculator calculator;
 @BeforeAll static void openExpensiveFixture(){System.out.println("BeforeAll: start shared fixture once for this class");}
 @AfterAll static void closeExpensiveFixture(){System.out.println("AfterAll: close shared fixture once for this class");}
 @BeforeEach void init(){calculator=new DiscountCalculator();}
 @Test void reproducesDoubleDiscountBugWithExpectedCorrectValue(){double result=calculator.finalPrice(1000,10,10);assertEquals(800,result,0.001);}
 @Test void capAppliedOnce(){assertEquals(700,calculator.finalPrice(1000,25,20),0.001);}
 @Test void zeroDiscount(){assertEquals(1000,calculator.finalPrice(1000,0,0),0.001);}
 @Test void rejectsNegativePrice(){assertThrows(IllegalArgumentException.class,()->calculator.finalPrice(-1,0,0));}
 @Test void rejectsDiscountOverOneHundred(){assertThrows(IllegalArgumentException.class,()->calculator.finalPrice(100,101,0));}
}
