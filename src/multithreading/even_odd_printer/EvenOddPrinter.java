package multithreading.even_odd_printer;

public class EvenOddPrinter {
    private boolean isOdd = true;
    private int counter = 1;
    private final int MAX = 10;
    public synchronized void evenPrinter() {
        while (counter < MAX) {
            if (isOdd) {
                try {
                    wait();
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupted();
                }
            }
            System.out.println("Thread2(Even)" + " " + counter);
            counter++;
            isOdd = true;
            notify();
        }
    }
    public synchronized void oddPrinter(){
    while(counter < MAX) {
        if (!isOdd) {
            try {
                wait();
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupted();
            }
        }
        System.out.println("Thread1(Odd)" + " " + counter);
        counter++;
        isOdd = false;
        notify();
    }
    }
}

class EvenOddPrinterMain {
    public static void main(String[] args) {
        EvenOddPrinter printer = new EvenOddPrinter();
        Thread t1 = new Thread(printer::oddPrinter);
        Thread t2 = new Thread(printer::evenPrinter);
        t1.start();
        t2.start();
    }
}
