package string;

public class TestStringStringBufferStringBuilder {
    public static void main(String[] args) {

        String s = "Sanjay";    //java 1.0
        StringBuffer sb = new StringBuffer("Sanjay");   // java1.0
        StringBuilder sbd = new StringBuilder("Sanjay");    // java1.5

        //Test immutability
        s.concat(" Harbola");
        sb.append(" Harbola");
        sbd.append(" Harbola");
        System.out.println("String is immutable : "+s);
        System.out.println("StringBuffer is not immutable : "+sb);
        System.out.println("StringBuilder is not immutable : "+sbd);


        String s1 = new String("java");
        String s2 = s1.intern();
        String s3 = "java";
        System.out.println(s1 == s2); // false
        System.out.println(s2 == s3); // true

    }
}
