package hexaware.day15;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Set1Main {
    record Order(int id,double amount,String pincode,boolean stock,boolean couponValid,String paymentMode){}
    static Optional<Order> findOrderById(List<Order> orders,int id){return orders.stream().filter(o->o.id()==id).findFirst();}
    public static void main(String[] args){
        List<Order> orders=new ArrayList<>();
        for(int i=1;i<=10;i++)orders.add(new Order(i,i*125.0,i%3==0?"12A456":"600001",i%4!=0,i%5!=0,i%2==0?"CARD":"UPI"));
        Predicate<Order> amount=o->o.amount()>0;
        Predicate<Order> pin=o->o.pincode().matches("\\d{6}");
        Predicate<Order> stock=Order::stock;
        Predicate<Order> coupon=Order::couponValid;
        Predicate<Order> payment=o->Set.of("UPI","CARD").contains(o.paymentMode());
        Predicate<Order> valid=amount.and(pin).and(stock).and(coupon).and(payment);
        Predicate<Order> highValue=o->o.amount()>500;
        System.out.println("Valid orders="+orders.stream().filter(valid).toList());
        System.out.println("High-value or valid="+orders.stream().filter(highValue.or(valid)).count());
        System.out.println("Invalid orders="+orders.stream().filter(valid.negate()).count());
        Function<Order,Double> base=Order::amount;
        UnaryOperator<Double> discount=v->v*0.95;
        BiFunction<Double,Double,Double> addTax=(v,rate)->v*(1+rate);
        orders.stream().limit(3).forEach(o->{double payable=addTax.apply(discount.apply(base.apply(o)),0.18);System.out.println("Order "+o.id()+" payable="+payable);});
        System.out.println(findOrderById(orders,3).map(Order::amount).orElse(0.0));
        try { findOrderById(orders,99).orElseThrow(()->new NoSuchElementException("Order not found")); }
        catch (NoSuchElementException ex) { System.out.println("orElseThrow handled: "+ex.getMessage()); }
        int threshold=500;
        Predicate<Order> captured=o->o.amount()>threshold; // threshold is effectively final
        System.out.println("Captured threshold matches="+orders.stream().filter(captured).count());
        Runnable oldStyle=new Runnable(){public void run(){System.out.println("Anonymous class replaced by lambda");}};
        Runnable lambda=()->System.out.println("Lambda equivalent");oldStyle.run();lambda.run();
    }
}
