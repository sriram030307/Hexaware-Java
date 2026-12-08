package hexaware.day16;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class Set1Main {
    static class PaymentException extends Exception {PaymentException(String m,Throwable c){super(m,c);}PaymentException(String m){super(m);}}
    static class ValidationException extends PaymentException {ValidationException(String m,Throwable c){super(m,c);}}
    static class ReconciliationException extends PaymentException {ReconciliationException(String m){super(m);}}
    static class InvalidAmountException extends Exception {InvalidAmountException(String m,Throwable c){super(m,c);}}
    record Payment(String id,String mode,double amount){}
    record Failure(String row,String type,String reason){}
    static Payment parse(String line)throws InvalidAmountException{
        String[] p=line.split(",",-1);if(p.length!=3)throw new IllegalArgumentException("Expected id,mode,amount");
        try{double amount=Double.parseDouble(p[2]);if(amount<=0)throw new InvalidAmountException("Amount must be positive",null);return new Payment(p[0],p[1],amount);}
        catch(NumberFormatException e){throw new InvalidAmountException("Amount is not numeric",e);}
    }
    static class AuditWriter implements AutoCloseable{
        public void write(String s){System.out.println("AUDIT "+s);}
        public void close(){System.out.println("AuditWriter closed");}
    }
    public static void main(String[] args)throws Exception{
        Path file=Path.of("payments.csv");
        List<String> rows=new ArrayList<>();rows.add("id,mode,amount");
        for(int i=1;i<=200;i++)rows.add("P"+i+","+(i%2==0?"UPI":"CARD")+","+(i%17==0?"bad":i%29==0?"-5":(i*10)+".00"));
        Files.write(file,rows);
        List<Payment> good=new ArrayList<>();List<Failure> bad=new ArrayList<>();
        try(BufferedReader reader=Files.newBufferedReader(file);AuditWriter audit=new AuditWriter()){
            String line;reader.readLine();int row=1;
            while((line=reader.readLine())!=null){row++;try{good.add(parse(line));}catch(InvalidAmountException|IllegalArgumentException ex){bad.add(new Failure(line,ex.getClass().getSimpleName(),ex.getMessage()));audit.write("rejected row "+row);}}
        }
        System.out.println("Valid="+good.size()+" failed="+bad.size());
        Map<String,Long> failures=bad.stream().collect(Collectors.groupingBy(Failure::type,TreeMap::new,Collectors.counting()));
        Map<String,Double> totals=good.stream().collect(Collectors.groupingBy(Payment::mode,TreeMap::new,Collectors.summingDouble(Payment::amount)));
        System.out.println("Failures by type="+failures);System.out.println("Amount by mode="+totals);
        System.out.println("Exception hierarchy: PaymentException -> ValidationException / ReconciliationException");
        System.out.println("Catch subclasses before the parent PaymentException.");
        System.out.println("Original NumberFormatException is retained as InvalidAmountException cause for malformed numeric values.");
        Files.write(Path.of("payment-error-report.txt"),bad.stream().map(Object::toString).toList());
    }
}
