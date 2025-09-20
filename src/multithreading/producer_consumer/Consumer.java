package multithreading.producer_consumer;

public class Consumer extends Thread {
    private final SharedResource sharedResource;
    public Consumer(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }
    @Override
    public void run() {
            try {
                while(true){
                    sharedResource.consumed();
                    Thread.sleep(800);
                }
            } catch (InterruptedException ie) {
                ie.printStackTrace();
            }
    }
}
