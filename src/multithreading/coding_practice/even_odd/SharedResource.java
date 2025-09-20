package multithreading.coding_practice.even_odd;

public class SharedResource {
    private boolean isOdd = false;
    public synchronized void oddPrinter(int number) throws InterruptedException{
        if(!isOdd){
            wait();
        }
        System.out.println("Number is odd : "+number);
        notify();
        isOdd = false;
    }
    public synchronized void evenPrinter(int number) throws InterruptedException{
        if(isOdd){
            wait();
        }
        System.out.println("Number is even : "+number);
        notify();
        isOdd = true;
    }
}
