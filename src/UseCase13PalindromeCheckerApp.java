import java.util.Stack;

public class UseCase13PalindromeCheckerApp {

    // Two Pointer Method
    public static boolean checkTwoPointer(String text) {

        int start = 0;
        int end = text.length() - 1;

        while (start < end) {
            if (text.charAt(start) != text.charAt(end))
                return false;

            start++;
            end--;
        }

        return true;
    }

    // Stack Method
    public static boolean checkStack(String text) {

        Stack<Character> stack = new Stack<>();

        for (char c : text.toCharArray()) {
            stack.push(c);
        }

        for (char c : text.toCharArray()) {
            if (c != stack.pop())
                return false;
        }

        return true;
    }

    public static void main(String[] args) {

        String text = "racecar";

        // Two Pointer timing
        long startTime = System.nanoTime();
        boolean result1 = checkTwoPointer(text);
        long endTime = System.nanoTime();

        long twoPointerTime = endTime - startTime;

        // Stack timing
        startTime = System.nanoTime();
        boolean result2 = checkStack(text);
        endTime = System.nanoTime();

        long stackTime = endTime - startTime;

        System.out.println("Two Pointer Result: " + result1);
        System.out.println("Execution Time: " + twoPointerTime + " ns");

        System.out.println();

        System.out.println("Stack Result: " + result2);
        System.out.println("Execution Time: " + stackTime + " ns");
    }
}
