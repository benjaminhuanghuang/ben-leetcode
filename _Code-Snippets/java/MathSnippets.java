public class MathSnippets {
    public static void main(String[] args) {
        System.out.println(isEven(4)); // true
        System.out.println(isEven(5)); // false
    }

    static boolean isEven(int n) {
        return (n & 1) == 0;
    }
}
