package com.hexaware.day18.loan;
import org.junit.jupiter.api.*;import org.junit.jupiter.params.ParameterizedTest;import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;
class LoanRulesTest {
 private LoanRules rules; private Applicant good;
 @BeforeEach void setUp(){rules=new LoanRules();good=new Applicant(30,80000,20000,750,true,1);}
 @AfterEach void tearDown(){rules=null;good=null;}
 @Test @Tag("smoke") @DisplayName("Eligible applicant passes all six checks") void eligible(){var d=rules.evaluate(good);assertAll(()->assertTrue(d.eligible()),()->assertEquals("Eligible",d.reason()));}
 @Test @Tag("regression") void ageLowerBoundaryAccepted(){assertTrue(rules.evaluate(new Applicant(21,50000,10000,700,true,0)).eligible());}
 @Test void ageUpperBoundaryAccepted(){assertTrue(rules.evaluate(new Applicant(60,50000,10000,700,true,0)).eligible());}
 @Test void ageBelowBoundaryRejected(){assertThrows(IllegalArgumentException.class,()->rules.evaluate(new Applicant(20,50000,10000,700,true,0)));}
 @Test void ageAboveBoundaryRejected(){assertThrows(IllegalArgumentException.class,()->rules.evaluate(new Applicant(61,50000,10000,700,true,0)));}
 @Test void unemployedRejected(){assertFalse(rules.evaluate(new Applicant(30,50000,10000,700,false,0)).eligible());}
 @Test void emiExactlyFortyPercentAccepted(){assertTrue(rules.evaluate(new Applicant(30,50000,20000,700,true,0)).eligible());}
 @Test void emiOverFortyPercentRejected(){assertFalse(rules.evaluate(new Applicant(30,50000,20001,700,true,0)).eligible());}
 @Test void threeExistingLoansRejected(){assertFalse(rules.evaluate(new Applicant(30,50000,10000,700,true,3)).eligible());}
 @Test void nullApplicantRejected(){assertThrows(IllegalArgumentException.class,()->rules.evaluate(null));}
 @Test void zeroIncomeRejected(){assertThrows(IllegalArgumentException.class,()->rules.evaluate(new Applicant(30,0,0,700,true,0)));}
 @Test void negativeEmiRejected(){assertThrows(IllegalArgumentException.class,()->rules.evaluate(new Applicant(30,50000,-1,700,true,0)));}
 @ParameterizedTest @CsvSource({"300,LOW","649,LOW","650,MEDIUM","749,MEDIUM","750,HIGH","900,HIGH"})
 void creditBands(int score,String band){assertEquals(band,rules.creditBand(score));}
 @ParameterizedTest @ValueSource(ints={299,901})
 void invalidCreditScores(int score){assertThrows(IllegalArgumentException.class,()->rules.creditBand(score));}
 @Test @Disabled("Demonstration of a disabled test; re-enable when policy owners approve this temporary rule")
 void pendingPolicyRule(){assertTrue(true);}
}
