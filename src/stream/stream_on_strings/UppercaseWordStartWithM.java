package stream.stream_on_strings;

import collections_for_stream.ListOfStrings;

public class UppercaseWordStartWithM {
    public static void main(String[] args) {
        System.out.println("-------------If we need list of all but capitalize word starts with 'M' -----------");
        new UppercaseWordStartWithM().AllButUpperCaseMonly();
        System.out.println("###################################################################################");

        System.out.println("-------------Words starts with 'M' and convert to uppercase -----------");
        new UppercaseWordStartWithM().UpperCaseMonly();
        System.out.println("###################################################################################");
    }

    private void UpperCaseMonly() {
        ListOfStrings.listOfFruits()
                .stream()
                .filter(fruit->fruit.startsWith("M"))
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }

    private void AllButUpperCaseMonly() {
        ListOfStrings.listOfFruits()
                .stream()
                .map(fruit->fruit.startsWith("M")?fruit.toUpperCase():fruit)
                .forEach(System.out::println);
    }
}
