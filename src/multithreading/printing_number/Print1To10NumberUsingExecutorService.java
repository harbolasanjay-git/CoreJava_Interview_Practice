package multithreading.printing_number;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Print1To10NumberUsingExecutorService {
    private static final int MAX = 10;
    private static AtomicInteger integer = new AtomicInteger(1);
    private final Object lock = new Object();
    public static void main(String[] args) {
        Print1To10NumberUsingExecutorService printer = new Print1To10NumberUsingExecutorService();
        ExecutorService executors = Executors.newFixedThreadPool(5);
        for(int i =1; i<=5; i++) {
            executors.submit(
                printer::printNumber
            );
        }
        executors.shutdown();
    }
    public synchronized void printNumber(){
        while (true) {
            synchronized (lock) {
                if (integer.get() <= MAX) {
                    System.out.println(Thread.currentThread().getName() + " printed: " + integer.getAndIncrement());
                }
            }
        }
    }
}
