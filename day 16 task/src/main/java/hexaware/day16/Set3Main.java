package hexaware.day16;
import java.util.*;
import java.util.stream.*;

public class Set3Main {
    record Sale(String orderId,String customer,String category,String region,String city,String month,double price,int quantity){}
    static class DataQualityException extends RuntimeException {DataQualityException(String m){super(m);}}
    static List<Sale> sample(){
        return List.of(new Sale("O1","Asha","Books","South","Chennai","2026-10",500,2),
            new Sale("O2","Ravi","Electronics","South","Chennai","2026-10",1200,1),
            new Sale("O3","Asha","Books","West","Mumbai","2026-11",300,3),
            new Sale("O4","Meena","Clothing","West","Pune","2026-11",800,2),
            new Sale("O5","Ravi","Books","South","Bengaluru","2026-12",200,4),
            new Sale("O6","John","Electronics","North","Delhi","2026-12",1500,1));
    }
    public static void main(String[] args){
        List<Sale> sales=sample();
        Map<String,Double> revenue=sales.stream().collect(Collectors.groupingBy(Sale::category,TreeMap::new,Collectors.summingDouble(s->s.price()*s.quantity())));
        List<Map.Entry<String,Double>> top=sales.stream().collect(Collectors.groupingBy(Sale::customer,Collectors.summingDouble(s->s.price()*s.quantity())))
            .entrySet().stream().sorted(Map.Entry.<String,Double>comparingByValue().reversed()).limit(3).toList();
        Map<Boolean,List<Sale>> highLow=sales.stream().collect(Collectors.partitioningBy(s->s.price()*s.quantity()>=1000));
        Map<String,Double> monthly=sales.stream().collect(Collectors.groupingBy(Sale::month,TreeMap::new,Collectors.summingDouble(s->s.price()*s.quantity())));
        Set<String> repeat=sales.stream().collect(Collectors.groupingBy(Sale::customer,Collectors.counting())).entrySet().stream().filter(e->e.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toSet());
        double basket=sales.stream().mapToDouble(s->s.price()*s.quantity()).average().orElse(0);
        Map<String,Map<String,Long>> regionCity=sales.stream().collect(Collectors.groupingBy(Sale::region,TreeMap::new,Collectors.groupingBy(Sale::city,TreeMap::new,Collectors.counting())));
        Map<String,Sale> byOrder=sales.stream().collect(Collectors.toMap(Sale::orderId,s->s,(a,b)->a));
        List<Sale> raw=new ArrayList<>(sales);raw.add(new Sale("O7","Bad","Books","South","Chennai","2026-12",Double.NaN,1));
        List<Sale> valid=new ArrayList<>();for(Sale s:raw){try{if(!Double.isFinite(s.price()))throw new DataQualityException("Missing/invalid price for "+s.orderId());valid.add(s);}catch(DataQualityException ex){System.out.println("Data quality issue: "+ex.getMessage());}}
        System.out.println("Revenue/category="+revenue);System.out.println("Top customers="+top);System.out.println("High/low partition sizes="+highLow.get(true).size()+"/"+highLow.get(false).size());
        System.out.println("Month sales="+monthly);System.out.println("Repeat customers="+repeat);System.out.println("Average basket="+basket);
        System.out.println("Region -> city -> order count="+regionCity);System.out.println("toMap order IDs="+byOrder.keySet());System.out.println("Valid rows continue="+valid.size());
        System.out.println("SQL reconciliation: sample reference totals; compare using the same filters, null policy, grouping keys and decimal rounding.");
        System.out.println("A loop is preferable for complex branching, early exits, checked exceptions or step-by-step debugging.");
    }
}
