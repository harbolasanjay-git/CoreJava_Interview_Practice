package stream.prime_fibonacci_other_series;

import java.util.Scanner;

public class PrimeNumbersBetweenTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first digit : \t");
        int first = sc.nextInt();
        System.out.print("Enter the second digit : \t");
        int second = sc.nextInt();

        System.out.print("Fibonacci Series between "+ first +" and " + second +" is : ");
        for(int i=first;i<second;i++){
            if(isPrime(i))
                System.out.print (i + ", ");
        }
    }

    public static boolean isPrime(int number) {
        boolean prime = true;
        for(int i = 2;i <= Math.sqrt(number);i++){
            if(number % i == 0){
                prime = false;
            }
        }
        return prime;
    }
}
