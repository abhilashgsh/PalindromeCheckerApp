import java.util.Stack;
import java.util.Queue;
import java.util.Deque;
import java.util.LinkedList;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "madam";

        // ===============================
        // UC1 : Application Entry Message
        // ===============================
        System.out.println("=================================");
        System.out.println("     Palindrome Checker App");
        System.out.println("     Version : 1.0");
        System.out.println("=================================");


        // ======================================
        // UC2 : Hardcoded Palindrome Check
        // ======================================
        if(word.equals("madam")) {
            System.out.println("\nUC2 Result: " + word + " is a Palindrome");
        } else {
            System.out.println("\nUC2 Result: " + word + " is NOT a Palindrome");
        }


        // ======================================
        // UC3 : Reverse String Method
        // ======================================
        String reversed = "";

        for(int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        if(word.equals(reversed)) {
            System.out.println("UC3 Result: " + word + " is a Palindrome");
        } else {
            System.out.println("UC3 Result: " + word + " is NOT a Palindrome");
        }


        // ======================================
        // UC4 : Character Array Two Pointer
        // ======================================
        char[] chars = word.toCharArray();

        int start = 0;
        int end = chars.length - 1;

        boolean isPalindrome = true;

        while(start < end) {

            if(chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }

            start++;
            end--;
        }

        if(isPalindrome) {
            System.out.println("UC4 Result: " + word + " is a Palindrome");
        } else {
            System.out.println("UC4 Result: " + word + " is NOT a Palindrome");
        }


        // ======================================
        // UC5 : Stack Based Palindrome Check
        // ======================================
        Stack<Character> stack = new Stack<>();

        for(int i = 0; i < word.length(); i++) {
            stack.push(word.charAt(i));
        }

        String stackReverse = "";

        while(!stack.isEmpty()) {
            stackReverse += stack.pop();
        }

        if(word.equals(stackReverse)) {
            System.out.println("UC5 Result: " + word + " is a Palindrome");
        } else {
            System.out.println("UC5 Result: " + word + " is NOT a Palindrome");
        }


        // ======================================
        // UC6 : Queue + Stack Palindrome Check
        // ======================================
        Stack<Character> stack2 = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        for(int i = 0; i < word.length(); i++) {

            stack2.push(word.charAt(i));
            queue.add(word.charAt(i));
        }

        boolean isPalindromeQS = true;

        while(!stack2.isEmpty()) {

            if(stack2.pop() != queue.remove()) {
                isPalindromeQS = false;
                break;
            }
        }

        if(isPalindromeQS) {
            System.out.println("UC6 Result: " + word + " is a Palindrome");
        } else {
            System.out.println("UC6 Result: " + word + " is NOT a Palindrome");
        }


        // ======================================
        // UC7 : Deque Based Palindrome Check
        // ======================================
        Deque<Character> deque = new LinkedList<>();

        for(int i = 0; i < word.length(); i++) {
            deque.add(word.charAt(i));
        }

        boolean isPalindromeDeque = true;

        while(deque.size() > 1) {

            if(deque.removeFirst() != deque.removeLast()) {
                isPalindromeDeque = false;
                break;
            }
        }

        if(isPalindromeDeque) {
            System.out.println("UC7 Result: " + word + " is a Palindrome");
        } else {
            System.out.println("UC7 Result: " + word + " is NOT a Palindrome");
        }

    }
}