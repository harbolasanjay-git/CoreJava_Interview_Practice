package multithreading.wait_notify_notifyAll;

import java.util.Scanner;

public class CalculatePrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(CalculatePrime.isPrime(num)){
            System.out.println(num +" is Prime!");
        } else {
            System.out.println(num +" is not Prime!");
        }
    }
    public static boolean isPrime(int num){
        int number = (int)Math.sqrt(num);
        for(int i = 2; i<=number; i++) {
            if ((num % i) == 0)
                return false;
        }
        return true;
    }
}
