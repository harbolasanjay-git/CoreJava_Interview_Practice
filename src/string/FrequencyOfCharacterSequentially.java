package string;

public class FrequencyOfCharacterSequentially {
    public static void main(String[] args) {
        String str = "aaaabbbccccddeefaabbfff";
        int counter = 1;
        for (int i = 0; i < str.length() - 1; i++) {
            if(str.charAt(i)==str.charAt(i+1)){
                counter++;
            } else {
                System.out.print(str.charAt(i) + "->" +counter +" ");
                counter = 1;
            }
            if(i==(str.length()-2)) {
                System.out.print(str.charAt(i)+"->"+counter);
            }
        }
    }
}
