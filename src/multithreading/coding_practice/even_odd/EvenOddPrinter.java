package multithreading.coding_practice.even_odd;

public class EvenOddPrinter {
    public static void main(String[] args) {
        SharedResource printer = new SharedResource();
        int max = 20;
        Thread oddThread = new Thread(new OddPrinter(printer,max));
        Thread evenThread = new Thread(new EvenPrinter(printer,max));

        oddThread.start();
        evenThread.start();
    }
}
