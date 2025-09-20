package multithreading.producer_consumer;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int CAPACITY = 5;
    public synchronized void produce(int value) throws InterruptedException {
        while (queue.size() == CAPACITY){
            wait();
        }
        queue.add(value);
        System.out.println("Produced value = "+value);
        notify();
    }

    public synchronized int consumed() throws InterruptedException {
        while (queue.isEmpty()){
            wait();
        }
        int value = queue.remove();
        System.out.println("Consumed value = "+value);
        notify();
        return value;
    }
}
