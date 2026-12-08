package hexaware.day16;
import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class Set2Main {
    record LogEntry(LocalDateTime time,String level,String service,String message,double responseMs){}
    static Optional<LogEntry> parse(String line){
        try{String[] p=line.split("\\|",5);if(p.length!=5)return Optional.empty();
            return Optional.of(new LogEntry(LocalDateTime.parse(p[0]),p[1],p[2],p[3],Double.parseDouble(p[4])));
        }catch(RuntimeException ex){return Optional.empty();}
    }
    public static void main(String[] args)throws Exception{
        Path path=Path.of("application.log");List<String> lines=new ArrayList<>();
        for(int i=0;i<1000;i++){String level=i%4==0?"ERROR":"INFO";lines.add("2026-12-08T%02d:%02d:00|%s|service-%d|%s|%d".formatted(8+i/3600,(i/60)%60,level,i%4,level.equals("ERROR")?"Failure-"+(i%13):"OK",20+i%150));}
        lines.add("malformed log row");Files.write(path,lines);
        List<LogEntry> entries;
        try(Stream<String> stream=Files.lines(path)){entries=stream.map(Set2Main::parse).flatMap(Optional::stream).toList();}
        System.out.println("Parsed entries="+entries.size()+" malformed="+(lines.size()-entries.size()));
        System.out.println("First 10 distinct errors="+entries.stream().filter(e->e.level().equals("ERROR")).map(LogEntry::message).distinct().sorted().limit(10).toList());
        Map<Integer,Long> perHour=entries.stream().filter(e->e.level().equals("ERROR")).collect(Collectors.groupingBy(e->e.time().getHour(),TreeMap::new,Collectors.counting()));
        Map<String,Double> avg=entries.stream().collect(Collectors.groupingBy(LogEntry::service,TreeMap::new,Collectors.averagingDouble(LogEntry::responseMs)));
        System.out.println("Errors per hour="+perHour);System.out.println("Average ms per service="+avg);
        OptionalDouble reduced=entries.stream().mapToDouble(LogEntry::responseMs).reduce(Double::max);
        OptionalDouble maximum=entries.stream().mapToDouble(LogEntry::responseMs).max();
        System.out.println("reduce max="+reduced+"; max()="+maximum);
        System.out.println("Services="+entries.stream().map(LogEntry::service).distinct().sorted().collect(Collectors.joining(", ")));
        long loopStart=System.nanoTime();long loopErrors=0;for(LogEntry e:entries)if(e.level().equals("ERROR"))loopErrors++;long loopTime=System.nanoTime()-loopStart;
        long streamStart=System.nanoTime();long streamErrors=entries.stream().filter(e->e.level().equals("ERROR")).count();long streamTime=System.nanoTime()-streamStart;
        long parallelStart=System.nanoTime();long parallelErrors=entries.parallelStream().filter(e->e.level().equals("ERROR")).count();long parallelTime=System.nanoTime()-parallelStart;
        System.out.println("1000-line comparison counts loop/stream/parallel="+loopErrors+"/"+streamErrors+"/"+parallelErrors);
        System.out.println("Nanoseconds loop/stream/parallel="+loopTime+"/"+streamTime+"/"+parallelTime+" (single run; not a benchmark)");
    }
}
