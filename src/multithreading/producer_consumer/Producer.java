package multithreading.producer_consumer;

public class Producer extends Thread{
    private final SharedResource sharedResource;
    public Producer(SharedResource sharedResource){
        this.sharedResource = sharedResource;
    }
    @Override
    public void run() {
        int value = 0;
            try {
                while (true) {
                    sharedResource.produce(value++);
                    Thread.sleep(500);
                }

            } catch (InterruptedException ie) {
                ie.printStackTrace();
            }
    }
}
