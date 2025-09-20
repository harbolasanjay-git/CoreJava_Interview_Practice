package multithreading.coding_practice;

class IncrementThread extends Thread {
    private final Counter counter;
    private final int incrementPerThread;

    public IncrementThread(Counter counter,int incrementPerThread) {
        this.counter = counter;
        this.incrementPerThread = incrementPerThread;
    }

    @Override
    public void run() {
        for(int i=0; i<incrementPerThread; i++){
            counter.increment();
        }
    }
}

class Counter {
    private int counter = 0;
    public synchronized void increment() {
        counter++;
    }
    public int getCounter(){
        return counter;
    }
}

public class SharedResourceCounter {
    public static void main(String[] args) {
        Counter counter = new Counter();
        int numThread = 5;
        int incrementPerThread = 10000;
        IncrementThread[] thread = new IncrementThread[numThread];

        for(int i = 0; i<numThread; i++){
            thread[i] = new IncrementThread(counter,incrementPerThread);
            thread[i].start();
        }

        // Wait for all threads to finish
        try {
            for (IncrementThread thread1: thread) {
                thread1.join();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Print the final count
        System.out.println("Final count: " + counter.getCounter());
    }
}
