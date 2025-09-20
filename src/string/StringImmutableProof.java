package string;

public class StringImmutableProof {
    public static void main(String[] args) {
        String original = "Hello";
        System.out.println("Original String: " + original);

        // Store the reference of the original string
        int originalHashCode = System.identityHashCode(original);
        System.out.println("Original HashCode: " + originalHashCode);

        // Attempt to modify the string
        String modified = original.concat(" World");
        System.out.println("Modified String: " + modified);

        // Get the hashcode of the modified string
        int modifiedHashCode = System.identityHashCode(modified);
        System.out.println("Modified HashCode: " + modifiedHashCode);

        // Check if original and modified strings are the same object
        if (originalHashCode == modifiedHashCode) {
            System.out.println("String is mutable.");
        } else {
            System.out.println("String is immutable.");
        }
    }
}

