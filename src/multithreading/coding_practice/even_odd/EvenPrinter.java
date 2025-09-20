package multithreading.coding_practice.even_odd;

public class EvenPrinter extends Thread{
    private final SharedResource printer;
    private final int MAX;

    public EvenPrinter(SharedResource printer,int MAX) {
        this.printer = printer;
        this.MAX = MAX;
    }

    @Override
    public void run() {
        for(int i = 2; i<=MAX ;i +=2){
            try {
                printer.evenPrinter(i);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
