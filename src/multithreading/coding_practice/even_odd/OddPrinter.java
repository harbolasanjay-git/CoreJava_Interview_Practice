package multithreading.coding_practice.even_odd;

public class OddPrinter extends Thread{
    private SharedResource printer;
    private final int MAX;
    public OddPrinter(SharedResource printer,int MAX) {
        this.printer = printer;
        this.MAX = MAX;
    }
    @Override
    public void run() {
        for(int i = 1; i<=MAX ; i +=2){
            try {
                printer.oddPrinter(i);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
