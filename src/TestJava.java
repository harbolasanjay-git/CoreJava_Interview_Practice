import java.util.*;
public class TestJava {
    public static void main(String[] args) {
        String str = "abcabcaa";
        String longestString = longestUniqueSubstring(str);
        System.out.println(longestString);
//abc
    }

        public static String longestUniqueSubstring(String str) {
            int n = str.length();
            int maxLength = 0;
            int start = 0;
            String longestSubstr = "";

            HashSet<Character> charSet = new HashSet<>();

            for (int end = 0; end < n; end++) {
                // If the character is already in the set, remove characters from the start until we remove the duplicate
                while (charSet.contains(str.charAt(end))) {
                    charSet.remove(str.charAt(start));
                    start++;
                }

                // Add the current character to the set
                charSet.add(str.charAt(end));

                // Update the longest substring if needed
                if (end - start + 1 > maxLength) {
                    maxLength = end - start + 1;
                    longestSubstr = str.substring(start, end + 1);
                }
            }

            return longestSubstr;
        }



}
