package multithreading.coding_practice;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PrintABC_20Times_ReentrantLock {
    private static final int COUNT = 20;
    private int state = 0;

    private final Lock lock = new ReentrantLock();
    private final Condition conditionA = lock.newCondition();
    private final Condition conditionB = lock.newCondition();
    private final Condition conditionC = lock.newCondition();

    public static void main(String[] args) {
        PrintABC_20Times_ReentrantLock printer = new PrintABC_20Times_ReentrantLock();
        Thread threadA = new Thread(()->printer.printChar('A',0, printer.conditionA, printer.conditionB));
        Thread threadB = new Thread(()->printer.printChar('B',1, printer.conditionB, printer.conditionC));
        Thread threadC = new Thread(()->printer.printChar('C',2, printer.conditionC, printer.conditionA));

        threadA.start();
        threadB.start();
        threadC.start();
    }

    public void printChar(char printchar, int targetState, Condition current, Condition next)
    {
        lock.lock();
        try {
            for (int i = 0; i < COUNT; i++) {
                while (state % 3 != targetState) {
                current.await();
                }
                System.out.print(printchar);
                state++;
                next.signal();
            }
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }
}
