package multithreading.executor_service.fixed_thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Print1To10Numbers {
    public static int counter = 1;
    public static void main(String[] args) {
Print1To10Numbers printer = new Print1To10Numbers();
        Runnable runnable = () ->{
          printer.getCounter();
        };

        ExecutorService executor = Executors.newFixedThreadPool(5);
        int x = 0;
        for(int i = 1; i <= 10; i++){
            executor.submit(runnable);
        }
        executor.shutdown();
    }

    public synchronized void getCounter() {
        System.out.println("Thread : " +Thread.currentThread().getName() + " ---> "+counter);
        counter++;
    }
}
