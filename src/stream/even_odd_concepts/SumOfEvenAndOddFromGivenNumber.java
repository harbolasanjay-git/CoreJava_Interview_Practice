package stream.even_odd_concepts;

import java.util.stream.IntStream;

public class SumOfEvenAndOddFromGivenNumber {
    public static void main(String[] args) {
        int number = 12345;
        String strNumber = String.valueOf(number);

        int sumOfEven = strNumber.chars().map(Character::getNumericValue).filter(n -> n % 2 == 0)
                .sum();

        int sumOfOdd = strNumber.chars().map(Character::getNumericValue).filter(n -> n % 2 != 0)
                .sum();

        System.out.println("Sum of even : "+sumOfEven);

        System.out.println("Sum of odd : "+sumOfOdd);
    }
}
