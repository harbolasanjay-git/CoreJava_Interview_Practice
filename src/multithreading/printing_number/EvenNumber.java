package multithreading.printing_number;

import multithreading.printing_number.SharedResource;

public class EvenNumber extends Thread{
    private final SharedResource sharedResource;
    private final int MAX;
    public EvenNumber(SharedResource resource, int MAX) {
        this.sharedResource = resource;
        this.MAX = MAX;
    }
    @Override
    public void run() {
        for(int i =2; i<=MAX; i+=2){
            try {
                sharedResource.evenPrinter(i);
            } catch (InterruptedException ie){
                interrupted();
            }
        }
    }
}
