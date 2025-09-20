package multithreading.coding_practice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class MultipleThreadSharedCounterVariable {
    private AtomicInteger counter = new AtomicInteger(0);
    public static void main(String[] args) {
        MultipleThreadSharedCounterVariable obj = new MultipleThreadSharedCounterVariable();
        ExecutorService service = Executors.newFixedThreadPool(5);
        for(int j=0;j<5;j++) {
            service.submit(() -> {
                for (int i = 0; i < 20; i++) {
                    obj.counter.incrementAndGet();
                    System.out.println(Thread.currentThread().getName()+" counter -->"+ obj.counter);
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }
        service.shutdown();
        //System.out.println(obj.counter);
    }
}
