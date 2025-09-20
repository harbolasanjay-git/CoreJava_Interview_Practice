package multithreading.producer_consumer;

public class ProducerConsumerExample {
    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();
        new Producer(sharedResource).start();
        new Consumer(sharedResource).start();
    }
}
