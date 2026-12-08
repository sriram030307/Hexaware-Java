package hexaware.day15;
import java.util.*;
import java.util.function.*;

public class Set2Main {
    @FunctionalInterface interface DiscountRule {
        double apply(double fee);
        default DiscountRule then(DiscountRule next){return fee->next.apply(apply(fee));}
    }
    record Student(String name,boolean sibling,boolean scholarship){}
    static double earlyBird(double fee){return fee*0.95;}
    public static void main(String[] args){
        DiscountRule early=fee->fee*0.90;
        DiscountRule sibling=fee->fee*0.95;
        DiscountRule scholarship=fee->fee-500;
        double fee=10000;
        double finalFee=early.then(sibling).then(scholarship).apply(fee);
        System.out.println("Fee after early-bird, sibling, scholarship="+finalFee);
        Function<Double,Double> addTax=v->v*1.05;
        Function<Double,Double> discount=v->v*0.9;
        System.out.println("andThen discount then tax="+discount.andThen(addTax).apply(fee));
        System.out.println("compose discount before tax="+addTax.compose(discount).apply(fee));
        // Static method reference
        Function<Double,Double> staticRef=Set2Main::earlyBird;
        // Bound instance reference
        Set2Main engine=new Set2Main();
        Supplier<String> bound=engine::label;
        // Unbound instance reference
        Function<String,String> unbound=String::toUpperCase;
        // Constructor reference
        Supplier<List<String>> constructor=ArrayList::new;
        System.out.println(staticRef.apply(fee)+" | "+bound.get()+" | "+unbound.apply("java")+" | "+constructor.get());
        Optional<String> supplied=Optional.of("Asha");
        System.out.println("Correct Optional consumption="+supplied.map(String::toUpperCase).orElse("UNKNOWN"));
        Optional<String> empty=Optional.empty();
        System.out.println("Fallback="+empty.orElse("Guest"));
        System.out.println("Avoid Optional as field/parameter; use it primarily as a return type.");
        System.out.println("Avoid isPresent()+get(); prefer map/orElse/orElseThrow or ifPresent.");
    }
    String label(){return "DiscountEngine";}
}
