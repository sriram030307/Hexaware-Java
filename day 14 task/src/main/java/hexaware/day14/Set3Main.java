package hexaware.day14;
import java.time.*;
import java.util.*;

public class Set3Main {
    record Course(String code,String name,int capacity){}
    record Learner(String id,String name,int score,boolean senior,LocalDateTime registered,String course){}
    static int totalCapacity(List<? extends Course> courses){return courses.stream().mapToInt(Course::capacity).sum();}
    public static void main(String[] args){
        List<Course> courses=List.of(new Course("J","Java",30),new Course("S","SQL",20));
        List<Learner> registrations=new ArrayList<>();
        for(int i=0;i<15;i++)registrations.add(new Learner("L"+i,"Learner"+i,60+i*2,i%4==0,LocalDateTime.of(2026,10,14,9,0).plusMinutes(i),"J"));
        registrations.add(registrations.get(2));registrations.add(registrations.get(5));
        Set<String> seen=new HashSet<>();List<Learner> unique=new ArrayList<>();
        for(Learner l:registrations)if(seen.add(l.id()+"|"+l.course()))unique.add(l);
        System.out.println("Duplicate registrations removed="+(registrations.size()-unique.size()));
        Comparator<Learner> priority=Comparator.comparing(Learner::registered).thenComparing(Learner::senior,Comparator.reverseOrder());
        PriorityQueue<Learner> waitlist=new PriorityQueue<>(priority);waitlist.addAll(unique);
        System.out.println("Promoted waitlist order:");while(!waitlist.isEmpty())System.out.println(waitlist.poll());
        Comparator<Learner> roster=Comparator.comparing(Learner::course).thenComparing(Comparator.comparingInt(Learner::score).reversed()).thenComparing(Learner::name);
        unique.sort(roster);System.out.println("Final roster="+unique);
        // TreeSet comparator includes id to retain distinct learners with equal scores.
        TreeSet<Learner> byScore=new TreeSet<>(Comparator.comparingInt(Learner::score).reversed().thenComparing(Learner::id));
        byScore.addAll(unique);System.out.println("Score TreeSet="+byScore);
        System.out.println("Total course capacity="+totalCapacity(courses));
        List<Integer> scores=new ArrayList<>(unique.stream().map(Learner::score).toList());
        Collections.sort(scores);System.out.println("Sorted scores="+scores);
        int target=scores.get(3);System.out.println("binarySearch("+target+")="+Collections.binarySearch(scores,target));
        Collections.reverse(scores);System.out.println("Reversed scores="+scores);
        List<Integer> immutable=Collections.unmodifiableList(new ArrayList<>(scores));
        try{immutable.add(100);}catch(UnsupportedOperationException ex){System.out.println("unmodifiableList blocks modification");}
        System.out.println("Arrays utility="+Arrays.toString(new int[]{3,1,2}));
    }
}
