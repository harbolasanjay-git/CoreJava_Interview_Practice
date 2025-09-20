package stream.stream_on_integers;

import collections_for_stream.ListOfIntegers;

import java.util.List;

public class FindPrimeNumberFromList {
    public static void main(String[] args) {
        System.out.println("Find the Prime Numbers from : "+ListOfIntegers.integerList());
        new FindPrimeNumberFromList().findPrimeNumber(ListOfIntegers.integerList());
    }

    private void findPrimeNumber(List<Integer> integers) {
        integers.stream()
                .filter(this::isPrime)
                .forEach(System.out::println);
    }

    private boolean isPrime(int number) {
        boolean isPrimeFlag = true;
        for(int i=2;i<=Math.sqrt(number);i++){
            if(number%i == 0)
                isPrimeFlag = false;
        }
        return isPrimeFlag;
    }
}
