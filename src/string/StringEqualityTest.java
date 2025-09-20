package string;

public class StringEqualityTest {
    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = new String("Hello");
        String s3 = "Hello";
        String s4 = s3.intern();

        System.out.print("s1==s2 ");
        System.out.println(s1==s2);//false

        System.out.print("s1==s3 ");
        System.out.println(s1==s3);//true

        System.out.print("s1==s4 ");
        System.out.println(s1==s4);//true

        System.out.print("s3==s4 ");
        System.out.println(s3==s4);//true

        System.out.print("s2==s4 ");
        System.out.println(s2==s4);//false

        /*try {
            String str1 = "Java String Quiz";
            System.out.println(str1.charAt(str1.toUpperCase().length()));
        } catch (Exception e) {
            e.printStackTrace();
        }*/

        /*
        It will throw the runtime exception with the error message as Exception in thread "main"
        java.lang.StringIndexOutOfBoundsException:
        begin 5, end 3, length 16. It’s because the end index is smaller than the start index.
         */

        /*String str2 = "Java String Quiz";
        System.out.println(str2.substring(5,3));*/

        String str2 = "Java String Quiz";
        System.out.println(str2.substring(5,8));

        String str11 = "abc";
        String str12 = new String("abc");
        System.out.print(str11==str12);
        System.out.println(str11==str12.intern());
    }
}
