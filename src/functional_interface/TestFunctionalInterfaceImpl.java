package functional_interface;

public class TestFunctionalInterfaceImpl {
    public static void main(String[] args) {
        Calculator addition = (a, b) -> a + b;
        Calculator subtraction = (a, b) -> a - b;
        System.out.println("Addition : " + addition.getMessage(4, 5));
        System.out.println("Subtraction : " + subtraction.getMessage(6, 3));
    }
}
