package functional_interface;

public class FunctionalImpl {
    public static void main(String[] args) {
        FunctionalExample functionalExample = (a,b) -> System.out.println(a + b);
        functionalExample.sum(5,4);
    }
}
