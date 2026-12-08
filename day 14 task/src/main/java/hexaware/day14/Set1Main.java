package hexaware.day14;
import java.time.*;
import java.util.*;

public class Set1Main {
    record Ticket(int number,String user,String summary,int priority,LocalDateTime created,String category,boolean resolved) {}
    static Comparator<Ticket> order=Comparator.comparingInt(Ticket::priority).reversed()
        .thenComparing(Ticket::created).thenComparingInt(Ticket::number);
    public static void main(String[] args){
        List<Ticket> input=new ArrayList<>();
        String[] users={"asha","ravi","meena","john","asha","ravi"};
        for(int i=0;i<30;i++)input.add(new Ticket(100+i,users[i%users.length],i%5==0?"Login issue":"Issue "+(i%9),
            i%5+1,LocalDateTime.of(2026,10,14,9,0).plusMinutes(i),"CAT"+(i%3),i%7==0));
        input.add(new Ticket(999,"asha","Login issue",5,LocalDateTime.of(2026,10,14,8,0),"CAT0",false));
        LinkedHashMap<String,Ticket> earliest=new LinkedHashMap<>();
        for(Ticket t:input){String key=t.user().toLowerCase()+"|"+t.summary().toLowerCase();earliest.merge(key,t,(a,b)->a.created().isBefore(b.created())?a:b);}
        LinkedHashSet<Ticket> unique=new LinkedHashSet<>(earliest.values());
        System.out.println("Input="+input.size()+" unique="+unique.size()+" removed="+(input.size()-unique.size()));
        List<Ticket> sorted=new ArrayList<>(unique);sorted.sort(order);System.out.println("Top sorted tickets:");sorted.stream().limit(5).forEach(System.out::println);
        PriorityQueue<Ticket> queue=new PriorityQueue<>(order);queue.addAll(unique);
        System.out.println("Priority queue service order:");for(int i=0;i<5&&!queue.isEmpty();i++)System.out.println(queue.poll());
        Map<String,Long> byCategory=new HashMap<>();Map<String,Long> byUser=new TreeMap<>();
        unique.forEach(t->{byCategory.merge(t.category(),1L,Long::sum);byUser.merge(t.user(),1L,Long::sum);});
        System.out.println("HashMap category counts (no order guarantee)="+byCategory);
        System.out.println("TreeMap user counts (key-sorted)="+byUser);
        Iterator<Ticket> it=sorted.iterator();while(it.hasNext())if(it.next().resolved())it.remove();
        System.out.println("After safe Iterator removal="+sorted.size());
        // Structural removal from a collection during enhanced-for can trigger fail-fast ConcurrentModificationException.
    }
}
