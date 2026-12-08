package hexaware.day13;
import java.util.*;
import java.time.Duration;

public class Set2Main {
    static final class InvoiceLine {
        final String description; final int quantity; final double unitPrice;
        InvoiceLine(String d,int q,double p){description=d;quantity=q;unitPrice=p;}
        double total(){return quantity*unitPrice;}
        public String toString(){return "%-24s %4d %10.2f %10.2f".formatted(description,quantity,unitPrice,total());}
    }
    static sealed abstract class Invoice permits RetailInvoice, CorporateInvoice {
        private static int next=1000;
        static { System.out.println("Invoice numbering initialized"); }
        static final double TAX_RATE=0.18;
        final int number=next++;
        final List<InvoiceLine> lines;
        Invoice(List<InvoiceLine> lines){this.lines=List.copyOf(lines);}
        double subtotal(){return lines.stream().mapToDouble(InvoiceLine::total).sum();}
        double tax(){return subtotal()*TAX_RATE;}
        double total(){return subtotal()+tax();}
        public String toString(){return "Invoice #"+number+" total="+total();}
        final String currency(double n){return "₹%,.2f".formatted(n);}
    }
    static final class RetailInvoice extends Invoice { RetailInvoice(List<InvoiceLine> l){super(l);} }
    static final class CorporateInvoice extends Invoice { CorporateInvoice(List<InvoiceLine> l){super(l);} }
    static String buildConcat(List<InvoiceLine> lines){String s="ITEM\\n";for(var l:lines)s+=l+"\\n";return s;}
    static String buildBuilder(List<InvoiceLine> lines){StringBuilder b=new StringBuilder("ITEM\\n");lines.forEach(l->b.append(l).append('\n'));return b.toString();}
    static String buildBuffer(List<InvoiceLine> lines){StringBuffer b=new StringBuffer("ITEM\\n");lines.forEach(l->b.append(l).append('\n'));return b.toString();}
    public static void main(String[] args){
        List<InvoiceLine> lines=new ArrayList<>();
        for(int i=1;i<=1000;i++)lines.add(new InvoiceLine("Product-"+i,1,10.0+i%7));
        long t=System.nanoTime();String c=buildConcat(lines);long concat=System.nanoTime()-t;
        t=System.nanoTime();String b=buildBuilder(lines);long builder=System.nanoTime()-t;
        t=System.nanoTime();String sb=buildBuffer(lines);long buffer=System.nanoTime()-t;
        System.out.println("1000 lines chars="+c.length());
        System.out.println("Single-run timings (ns): concat="+concat+", StringBuilder="+builder+", StringBuffer="+buffer);
        Invoice retail=new RetailInvoice(lines.subList(0,2));
        System.out.println("\\n"+ "DESCRIPTION               QTY UNIT PRICE      TOTAL");
        lines.subList(0,2).forEach(System.out::println);
        System.out.println("Subtotal="+retail.currency(retail.subtotal())+" Tax="+retail.currency(retail.tax())+" Total="+retail.currency(retail.total()));
        Object invoice=retail;
        if(invoice instanceof RetailInvoice ri)System.out.println("Retail format: "+ri);
        else if(invoice instanceof CorporateInvoice ci)System.out.println("Corporate format: "+ci);
        System.out.println("Text block template:\\n%s%nInvoice: %d%nTotal: %s".formatted("-----",retail.number,retail.currency(retail.total())));
    }
}
