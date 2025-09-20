package stream.prime_fibonacci_other_series;

import java.util.ArrayList;

public class FibonacciSeries {
    public static void main(String[] args) {
        //Print fibonacci Series between 0 to 50
        ArrayList<Integer> fibonacci = new ArrayList<>();
        fibonacci.add(0);
        fibonacci.add(1);
        for(int i = 0; (fibonacci.get(i)+fibonacci.get(i+1))<50; i++){
            fibonacci.add(fibonacci.get(i)+fibonacci.get(i+1));
        }
        System.out.println(fibonacci);

        System.out.println("Fibonacci series........");
        printFibonacciSeries();
    }

    public static void printFibonacciSeries(){
        int first = 0;
        int second = 1;
        int next = 0;
        System.out.println(first + "\n" +second);
        for (int i = first; next < 50 ; i++){
            next = first + second;
            first = second;
            second = next;
            System.out.println(next);
        }
    }
}
