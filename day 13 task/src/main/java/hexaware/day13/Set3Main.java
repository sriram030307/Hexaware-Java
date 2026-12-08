package hexaware.day13;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Set3Main {
    record Learner(String id,String name) {}
    record Course(String code,String title) {}
    record AttendanceRecord(Learner learner, Course course, LocalDate date, char status) {}
    static String report(List<AttendanceRecord> records) {
        Map<Learner, long[]> totals=new LinkedHashMap<>();
        for(var r:records){long[] a=totals.computeIfAbsent(r.learner(),k->new long[2]);a[1]++;if(r.status()=='P')a[0]++;}
        StringBuilder out=new StringBuilder("%-8s %-18s %8s %8s%n".formatted("ID","LEARNER","PRESENT","RATE"));
        totals.forEach((l,a)->out.append("%-8s %-18s %8d %7.1f%%%n".formatted(l.id(),l.name(),a[0],100.0*a[0]/a[1])));
        return out.toString();
    }
    public static void main(String[] args){
        Learner a=new Learner("L101","Asha"), b=new Learner("L102","Ravi");
        Course java=new Course("J01","Java");
        Map<Learner,Map<Course,List<AttendanceRecord>>> data=new HashMap<>();
        List<String> raw=List.of("L101|Asha|2024-03-01|P","L102|Ravi|2024-03-01|A","BROKEN|ROW","L101|Asha|2024-03-02|P");
        List<AttendanceRecord> all=new ArrayList<>();
        for(String line:raw){
            try{String[] p=line.split("\\|");if(p.length!=4||p[3].length()!=1)throw new IllegalArgumentException("Expected 4 fields");
                Learner learner=p[0].equals("L101")?a:b;
                all.add(new AttendanceRecord(learner,java,LocalDate.parse(p[2]),p[3].charAt(0)));
            }catch(RuntimeException ex){System.out.println("Malformed row: "+line+" ("+ex.getMessage()+")");}
        }
        data.computeIfAbsent(a,k->new HashMap<>()).put(java,all.stream().filter(x->x.learner().equals(a)).toList());
        System.out.println(report(all));
        System.out.println("String repeat="+ "=-".repeat(12));
        System.out.println("String join="+String.join(", ",List.of("Java","SQL","JDBC")));
        String immutable="  attendance  ";System.out.println("strip result="+immutable.strip()+", original=["+immutable+"]");
        System.out.println("StringBuilder mutable="+new StringBuilder("A").append("B"));
        StringBuffer shared=new StringBuffer();Runnable task=()->{for(int i=0;i<100;i++)shared.append("x");};
        Thread t1=new Thread(task),t2=new Thread(task);try{t1.start();t2.start();t1.join();t2.join();}catch(InterruptedException e){Thread.currentThread().interrupt();}
        System.out.println("StringBuffer concurrent length="+shared.length());
        System.out.println("Record is immutable: "+all.get(0));
    }
}
