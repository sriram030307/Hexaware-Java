package hexaware.day13;
import java.util.*;
import java.util.function.*;

public class Set1Main {
    static final class Customer {
        final String name, email, phone;
        Customer(String name, String email, String phone) {
            this.name = name.strip(); this.email = normalize(email); this.phone = phone;
        }
        static String normalize(String email) { return email == null ? "" : email.strip().toLowerCase(Locale.ROOT); }
        @Override public boolean equals(Object o) {
            return o instanceof Customer c && email.equals(c.email);
        }
        @Override public int hashCode() { return Objects.hash(email); }
        @Override public String toString() { return "Customer{name='%s', email='%s', phone='%s'}".formatted(name,email,mask(phone)); }
    }
    record CustomerRecord(String name, String email, String phone) {
        CustomerRecord { name=name.strip(); email=Customer.normalize(email); }
    }
    static String mask(String phone) {
        String digits = phone.replaceAll("\\D", "");
        return digits.length() < 4 ? "****" : "*".repeat(digits.length()-4)+digits.substring(digits.length()-4);
    }
    interface Notifier {
        void send(String to, String message);
        default void audit(String message) { System.out.println("AUDIT: "+message); }
        static boolean validAddress(String value) { return value != null && value.contains("@"); }
    }
    static class EmailNotifier implements Notifier {
        public void send(String to,String message){System.out.println("EMAIL to "+to+": "+message);}
    }
    static class SmsNotifier implements Notifier {
        public void send(String to,String message){System.out.println("SMS to "+mask(to)+": "+message);}
    }
    interface Auditable {} // marker: identifies a type; no methods
    @FunctionalInterface interface NameFormatter { String format(String value); }
    public static void main(String[] args) {
        Set<Customer> customers = new HashSet<>(List.of(
            new Customer("Asha"," ASHA@example.com ","9876543210"),
            new Customer("Asha V","asha@example.com","9876500000"),
            new Customer("Ravi","ravi@example.com","9123456780")));
        System.out.println("Unique customers by normalized email = "+customers.size());
        customers.forEach(System.out::println);
        CustomerRecord r1 = new CustomerRecord("Asha","ASHA@example.com","9876543210");
        CustomerRecord r2 = new CustomerRecord("Asha V","asha@example.com","9876500000");
        System.out.println("Records compare all components: "+r1.equals(r2));
        String raw = "  sRiRaM venkatesan  ";
        String cleaned = raw.strip().toLowerCase(Locale.ROOT);
        String[] names = cleaned.split("\\s+",2);
        System.out.println("Original remains: ["+raw+"]; cleaned="+cleaned+"; first="+names[0]);
        System.out.println("Masked phone="+mask("9876543210"));
        String a = new String("CRM"), b = "CRM", c = "CRM";
        System.out.println("new String == literal: "+(a==b)+", literal == literal: "+(b==c)+", equals: "+a.equals(b));
        Notifier notifier = new EmailNotifier();
        notifier.send("asha@example.com","Welcome"); notifier.audit("notification sent");
        System.out.println("Valid email? "+Notifier.validAddress("asha@example.com"));
        NameFormatter formatter = String::toUpperCase;
        System.out.println(formatter.format("customer"));
    }
}
