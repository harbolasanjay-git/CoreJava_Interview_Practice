package polymorphism.Overriding;

public class Child extends Parent{
    public static void main(String[] args) {
        Child child = new Child();
        child.m1();
    }
    //A compile time error when try to override the static method.
    //@Override
    public static void staticM1() {
        System.out.println("Child staticM1()");
    }
}
