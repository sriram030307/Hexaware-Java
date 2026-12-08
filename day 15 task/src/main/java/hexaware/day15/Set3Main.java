package hexaware.day15;
import java.time.*;
import java.time.format.*;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.*;

public class Set3Main {
    record Invoice(String id,LocalDate invoiceDate,String zone,double amount){}
    static LocalDate nextWorkingDay(LocalDate date,Set<LocalDate> holidays){
        LocalDate d=date.plusDays(1);while(d.getDayOfWeek()==DayOfWeek.SATURDAY||d.getDayOfWeek()==DayOfWeek.SUNDAY||holidays.contains(d))d=d.plusDays(1);return d;
    }
    public static void main(String[] args){
        LocalDate invoiceDate=LocalDate.of(2026,11,1), due=invoiceDate.plusDays(30);
        LocalDate today=LocalDate.of(2026,12,8);
        System.out.println("Due date="+due+" overdue days="+Math.max(0,ChronoUnit.DAYS.between(due,today)));
        System.out.println("Period="+Period.between(invoiceDate,due));
        Instant instant=Instant.parse("2026-12-08T06:30:00Z");
        for(String zone:List.of("UTC","Asia/Kolkata","America/New_York"))System.out.println(zone+" => "+instant.atZone(ZoneId.of(zone)));
        System.out.println("Instant is a global timeline point; LocalDateTime has no zone/offset.");
        Set<LocalDate> holidays=Set.of(LocalDate.of(2026,12,10));
        System.out.println("Next working day="+nextWorkingDay(LocalDate.of(2026,12,9),holidays));
        DateTimeFormatter iso=DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter words=DateTimeFormatter.ofPattern("d MMM uuuu",Locale.ENGLISH);
        String formatted=iso.format(due);System.out.println("Formatted="+formatted+" parsed="+LocalDate.parse(formatted,iso));
        System.out.println("Second format="+words.format(due));
        try{LocalDate.parse("31-02-2026",iso);}catch(DateTimeParseException ex){System.out.println("Handled invalid date: "+ex.getParsedString());}
        List<Invoice> invoices=List.of(new Invoice("I1",LocalDate.of(2026,10,1),"Asia/Kolkata",1000),
            new Invoice("I2",LocalDate.of(2026,10,20),"America/New_York",2000),
            new Invoice("I3",LocalDate.of(2026,11,1),"UTC",1500));
        Supplier<LocalDate> clock=()->today;
        Consumer<Invoice> printer=i->System.out.println(i.id()+" due "+i.invoiceDate().plusDays(30));
        BiPredicate<Invoice,LocalDate> overdue=(i,now)->i.invoiceDate().plusDays(30).isBefore(now);
        invoices.forEach(printer);
        invoices.stream().filter(i->overdue.test(i,clock.get())).sorted(Comparator.comparing(i->i.invoiceDate().plusDays(30))).forEach(System.out::println);
    }
}
