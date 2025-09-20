package multithreading.printing_number;

public class EvenOddPrinter {

    public static void main(String[] args) {
        final SharedResource resource = new SharedResource();
        final int MAX = 20;
        EvenNumber even = new EvenNumber(resource,MAX);
        OddNumber odd = new OddNumber(resource,MAX);

        odd.start();
        even.start();
    }
}
