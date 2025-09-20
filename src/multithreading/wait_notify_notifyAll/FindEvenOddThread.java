package multithreading.wait_notify_notifyAll;

public class FindEvenOddThread {
    public static boolean isEvenTurn = false;
    public final int MAX_NUMBER = 20;
    public static Object lock = new Object();

    public static void main(String[] args) {
        Runnable even = () -> {
            for(int i = 2; i<=20 ; i+=2) {
                synchronized (lock) {
                    while (!isEvenTurn) {
                        try {
                            lock.wait();
                        } catch (InterruptedException ie){
                            ie.printStackTrace();
                        }
                    }
                    System.out.println(i + " is an Even number!");
                    isEvenTurn = false;
                    lock.notify();
                }
            }
        };

        Runnable odd = () -> {
            for(int i = 1; i<=20 ; i+=2) {
                synchronized (lock) {
                    while (isEvenTurn) {
                        try {
                            lock.wait();
                        } catch (InterruptedException ie){
                            ie.printStackTrace();
                        }
                    }
                    System.out.println(i + " is an Odd number!");
                    isEvenTurn = true;
                    lock.notify();
                }
            }
        };

        Thread evenThread = new Thread(even);
        Thread oddThread = new Thread(odd);

        oddThread.start();
        evenThread.start();
    }
}
