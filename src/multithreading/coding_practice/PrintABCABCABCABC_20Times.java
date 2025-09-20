package multithreading.coding_practice;

public class PrintABCABCABCABC_20Times{
    private static final int COUNT = 20;
    private int state = 0;

    public static void main(String[] args) {
        PrintABCABCABCABC_20Times printer = new PrintABCABCABCABC_20Times();

        Thread threadA = new Thread(()-> printer.printChar('A',0));
        Thread threadB = new Thread(()-> printer.printChar('B',1));
        Thread threadC = new Thread(()-> printer.printChar('C',2));

        threadA.start();
        threadB.start();
        threadC.start();
    }

    public synchronized void printChar(char print, int targetState) {

        for(int i = 0; i < 20; i++)
        {
            while(state % 3 != targetState){
                try{
                    wait();
                } catch (InterruptedException ie){
                    Thread.currentThread().interrupt();
                }
            }
            System.out.print(print);
            state++;
            notifyAll();
        }
    }
}
