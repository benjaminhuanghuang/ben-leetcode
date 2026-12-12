import java.util.*;

public class StringSnippets {
    public static void main(String[] args) {
        // string * N
        String str = "abc";
        System.out.println(str.repeat(3)); // abcabcabc

        // Sort string
        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        String sorted = new String(chars);

        // Replace character at specific index in a string
        System.out.println(replaceCharAt(str, 1, "x")); // axc

        // Get char from ASCII code
        System.out.println((char) 97); // a
        for (int k = 0; k < 26; k++) {
            System.out.println((char) (97 + k)); // a b c ... z
        }

        // Replace
        String s = "";
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        System.out.println(toUpperCaseUsingASCII('a')); // Output: 'A'
        System.out.println(toUpperCaseUsingASCII('z')); // Output: 'Z'
        System.out.println(toUpperCaseUsingASCII('A')); // Output: 'A'
        System.out.println(toUpperCaseUsingASCII('1')); // Output: '1'

        // split string / count whitespace-separated segments
        System.out.println(countSegments("Hello, my name is John")); // 5

        // lowercase <-> uppercase via XOR bit trick
        char[] S = {'a', 'b', 'c'};
        int i = 0;
        S[i] = (char) (S[i] ^ (1 << 5));
        // Backtrack
        S[i] = (char) (S[i] ^ (1 << 5));
    }

    // Function to check if a string contains only letters
    static boolean isOnlyLetters(String str) {
        return str.matches("^[a-zA-Z]+$");
    }

    // Function to check if a string contains only numbers
    static boolean isOnlyNumbers(String str) {
        return str.matches("^[0-9]+$");
    }

    // Function to check if a string contains both letters and numbers
    static boolean containsLettersAndNumbers(String str) {
        return str.matches(".*[a-zA-Z].*") && str.matches(".*[0-9].*");
    }

    static boolean isAlphanumeric(String str) {
        return str.matches(".*[a-zA-Z].*") || str.matches(".*[0-9].*");
    }

    static boolean isAlphanumeric2(char c) {
        return (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9');
    }

    static String replaceCharAt(String str, int index, String replacement) {
        if (index < 0 || index >= str.length()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        return str.substring(0, index) + replacement + str.substring(index + 1);
    }

    /*--------------------------------
    Convert a char to uppercase using ASCII values
    ---------------------------------*/
    static char toUpperCaseUsingASCII(char c) {
        // Check if the character is a lowercase letter (a-z)
        if (c >= 'a' && c <= 'z') {
            // Convert to uppercase by subtracting 32 from the ASCII code
            return (char) (c - 32);
        }
        // If the character is not a lowercase letter, return it as is
        return c;
    }

    static int countSegments(String s) {
        String trimmed = s.trim();
        if (trimmed.isEmpty()) return 0;
        return trimmed.split("\\s+").length;
    }
}
