package com.hexaware.day17.learner;
import com.hexaware.day17.common.ConnectionFactory;import java.util.concurrent.*;
public class LearnerDemo {
 public static void main(String[] args)throws Exception{
  var dao=new LearnerDao(ConnectionFactory.dataSource());
  long start=System.nanoTime();System.out.println("View learners: "+dao.view());
  System.out.println("Batch entries executed: "+dao.batchProgress(1)+" in "+((System.nanoTime()-start)/1_000_000)+" ms");
  try(var pool=Executors.newFixedThreadPool(10)){
   var tasks=new java.util.ArrayList<Callable<String>>();
   for(long id=1;id<=50;id++){final long learnerId=id;tasks.add(()->dao.find(learnerId).map(x->x.name()+":"+x.progress()).orElse("missing"));}
   for(Future<String> f:pool.invokeAll(tasks,10,TimeUnit.SECONDS))if(!f.isCancelled())System.out.println(f.get());
  }
 }
}
