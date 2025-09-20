package multithreading.printing_number;

public class Print1To10NumberInSequenceBy10Threads {
    private static final int MAX = 10;
    private int counter = 1;
    public static void main(String[] args) {
        Print1To10NumberInSequenceBy10Threads print = new Print1To10NumberInSequenceBy10Threads();
        for(int i = 1; i<=MAX; i++)
        {
            int threadNumber = i;
            new Thread(()->{
                  print.printNumberInOrder(threadNumber);
            }).start();
        }

    }
    public synchronized void printNumberInOrder(int number) {
        while(counter<=MAX) {
            if(counter!=number) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }else {
                System.out.println(Thread.currentThread().getName() + " "+number);
                counter++;
                notifyAll();
            }
        }
    }
}
