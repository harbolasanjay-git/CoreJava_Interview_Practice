package multithreading.printing_number;

import multithreading.printing_number.SharedResource;

public class OddNumber extends Thread{
    private final SharedResource sharedResource;
    private final int MAX;
    public OddNumber(SharedResource resource, int MAX) {
        this.sharedResource = resource;
        this.MAX = MAX;
    }
    @Override
    public void run() {
        for(int i =1; i<=MAX; i+=2){
            try {
                sharedResource.oddPrinter(i);
            } catch (InterruptedException ie){
                interrupted();
            }
        }
    }
}
