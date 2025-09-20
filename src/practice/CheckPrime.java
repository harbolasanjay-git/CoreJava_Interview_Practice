package practice;

import java.util.Scanner;

public class CheckPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check if prime:");
        int number = sc.nextInt();
        System.out.println(" You entered number " + (isPrime(number) ? number+" is prime." : number+" is not prime."));
    }
    public static boolean isPrime(Integer num){
        if(num < 2) {
            return false;
        }
        for(int i = 2; i <= Math.sqrt(num); i++) {
            if(num % i == 0)
                return false;
        }
        return true;
    }
}
