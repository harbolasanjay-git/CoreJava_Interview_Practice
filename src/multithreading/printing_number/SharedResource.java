package multithreading.printing_number;

public class SharedResource {
    private static boolean isOdd = true;
    public synchronized void evenPrinter(int number) throws InterruptedException{
        if(!isOdd){
            wait();
        }
        System.out.println(number + " is even.");
        notify();
        isOdd = true;
    }

    public synchronized void oddPrinter(int number) throws InterruptedException{
        if(isOdd){
            wait();
        }
        System.out.println(number + " is odd.");
        notify();
        isOdd = false;
    }
}
