import java.util.*;

interface PalindromeStrategy {
    boolean check(String text);
}

class StackStrategy implements PalindromeStrategy {

    public boolean check(String text) {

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
}

class DequeStrategy implements PalindromeStrategy {

    public boolean check(String text) {

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : text.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast())
                return false;
        }

        return true;
    }
}

public class UseCase12PalindromeCheckerApp {

    public static void main(String[] args) {

        String text = "madam";

        // Choose strategy dynamically
        PalindromeStrategy strategy = new StackStrategy();
        //PalindromeStrategy strategy = new DequeStrategy();

        if (strategy.check(text))
            System.out.println(text + " is a Palindrome");
        else
            System.out.println(text + " is NOT a Palindrome");
    }
}