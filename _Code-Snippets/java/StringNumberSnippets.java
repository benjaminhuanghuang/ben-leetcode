public class StringNumberSnippets {
    public static void main(String[] args) {
        // Integer.parseInt / Double.parseDouble throw NumberFormatException
        // if ANY part of the string is not a valid number (unlike JS's parseFloat/parseInt).
        String str = "123";
        int num = Integer.parseInt(str);
        System.out.println(num); // 123

        double d = Double.parseDouble("123.45");
        System.out.println(d); // 123.45

        // Helper to check if a string is numeric without throwing
        System.out.println(isNumeric("123.45")); // true
        System.out.println(isNumeric("12x3.45")); // false

        // Manual partial parse: stop at the first non-digit character
        // (equivalent to JS's parseFloat("12x3.45xxx") -> 12)
        System.out.println(parseLeadingInt("12x3.45xxx")); // 12
    }

    static boolean isNumeric(String token) {
        try {
            Double.parseDouble(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Parses leading digits only, stopping at the first non-digit character.
    static int parseLeadingInt(String s) {
        int i = 0, n = s.length();
        while (i < n && Character.isDigit(s.charAt(i))) {
            i++;
        }
        return i == 0 ? 0 : Integer.parseInt(s.substring(0, i));
    }
}
