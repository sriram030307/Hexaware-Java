package hexaware.day14;
import java.util.*;

public class Set2Main {
    record Supplier(String id,String name) implements Comparable<Supplier> {
        public int compareTo(Supplier other){return id.compareTo(other.id);}
    }
    static class Product implements Comparable<Product>{
        final String sku,name,category; int stock;
        Product(String sku,String name,String category,int stock){this.sku=sku;this.name=name;this.category=category;this.stock=stock;}
        public int compareTo(Product p){int c=category.compareTo(p.category);if(c!=0)return c;c=Integer.compare(p.stock,stock);return c!=0?c:name.compareTo(p.name);}
        public String toString(){return sku+" "+category+" "+name+" stock="+stock;}
    }
    static class Repository<T extends Comparable<? super T>>{
        private final Map<String,T> values=new HashMap<>();
        void save(String id,T value){values.put(id,value);}
        Optional<T> find(String id){return Optional.ofNullable(values.get(id));}
        List<T> sorted(){return values.values().stream().sorted().toList();}
    }
    record Movement(String sku,int delta,String reason){}
    public static void main(String[] args){
        Map<String,Product> inventory=new HashMap<>();
        inventory.put("P01",new Product("P01","Keyboard","Accessories",4));
        inventory.put("P02",new Product("P02","Monitor","Electronics",12));
        inventory.put("P03",new Product("P03","Mouse","Accessories",2));
        inventory.put("P04",new Product("P04","Laptop","Electronics",3));
        inventory.put("P05",new Product("P05","Webcam","Electronics",8));
        inventory.put("P06",new Product("P06","Desk","Furniture",1));
        inventory.get("P02").stock=10; inventory.remove("P06");
        System.out.println("Low stock (<5):");inventory.values().stream().filter(p->p.stock<5).forEach(System.out::println);
        System.out.println("Comparable order: "+inventory.values().stream().sorted().toList());
        Comparator<Product> byStock=Comparator.comparingInt((Product p)->p.stock).reversed().thenComparing(p->p.name);
        System.out.println("Alternative stock order: "+inventory.values().stream().sorted(byStock).toList());
        ArrayDeque<Movement> recent=new ArrayDeque<>();
        for(int i=1;i<=12;i++){recent.addLast(new Movement("P0"+(i%5+1),i%2==0?2:-1,"movement-"+i));if(recent.size()>10)recent.removeFirst();}
        System.out.println("Last 10 movements="+recent);
        Repository<Product> products=new Repository<>();inventory.forEach(products::save);
        Repository<Supplier> suppliers=new Repository<>();suppliers.save("S1",new Supplier("S1","Northwind"));
        System.out.println("Products sorted="+products.sorted());System.out.println("Supplier="+suppliers.find("S1"));
        Integer x=127,y=127,m=128,n=128;Integer boxed=42;int primitive=boxed;
        System.out.println("Autobox/unbox="+primitive+"; 127 == 127: "+(x==y)+"; 128 == 128: "+(m==n)+"; equals: "+m.equals(n));
    }
}
