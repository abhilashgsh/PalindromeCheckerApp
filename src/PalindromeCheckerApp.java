public class PalindromeCheckerApp {
    import java.util.*;

    // Node class for Linked List (UC8)
    class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    // Strategy Interface (UC12)
    interface PalindromeStrategy {
        boolean check(String str);
    }

    // Stack Strategy
    class StackStrategy implements PalindromeStrategy {
        public boolean check(String str) {
            Stack<Character> stack = new Stack<>();

            for(char c : str.toCharArray())
                stack.push(c);

            for(char c : str.toCharArray())
                if(c != stack.pop())
                    return false;

            return true;
        }
    }

    // Deque Strategy
    class DequeStrategy implements PalindromeStrategy {
        public boolean check(String str) {
            Deque<Character> dq = new ArrayDeque<>();

            for(char c : str.toCharArray())
                dq.add(c);

            while(dq.size() > 1) {
                if(dq.removeFirst() != dq.removeLast())
                    return false;
            }
            return true;
        }
    }

    // OOP Service Class (UC11)
    class PalindromeChecker {

        // UC9 Recursive
        boolean recursiveCheck(String str, int start, int end) {
            if(start >= end)
                return true;

            if(str.charAt(start) != str.charAt(end))
                return false;

            return recursiveCheck(str, start + 1, end - 1);
        }

        // UC11 Simple check
        boolean checkPalindrome(String str) {

            int left = 0;
            int right = str.length() - 1;

            while(left < right) {

                if(str.charAt(left) != str.charAt(right))
                    return false;

                left++;
                right--;
            }

            return true;
        }
    }

    public class PalindromeCheckerApp {

        // Build Linked List (UC8)
        static Node buildList(String str) {

            Node head = null, tail = null;

            for(char c : str.toCharArray()) {

                Node node = new Node(c);

                if(head == null) {
                    head = tail = node;
                } else {
                    tail.next = node;
                    tail = node;
                }
            }

            return head;
        }

        // Reverse Linked List
        static Node reverse(Node head) {

            Node prev = null;
            Node curr = head;

            while(curr != null) {
                Node next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            return prev;
        }

        // UC8 Linked List Palindrome
        static boolean linkedListPalindrome(String str) {

            Node head = buildList(str);

            if(head == null || head.next == null)
                return true;

            Node slow = head;
            Node fast = head;

            while(fast.next != null && fast.next.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }

            Node secondHalf = reverse(slow.next);
            Node firstHalf = head;

            while(secondHalf != null) {

                if(firstHalf.data != secondHalf.data)
                    return false;

                firstHalf = firstHalf.next;
                secondHalf = secondHalf.next;
            }

            return true;
        }

        // UC10 Ignore spaces & case
        static boolean ignoreCasePalindrome(String str) {

            str = str.replaceAll("\\s+", "").toLowerCase();

            int left = 0;
            int right = str.length() - 1;

            while(left < right) {

                if(str.charAt(left) != str.charAt(right))
                    return false;

                left++;
                right--;
            }

            return true;
        }

        // UC13 Performance comparison
        static void performanceTest(String str) {

            long start = System.nanoTime();
            linkedListPalindrome(str);
            long end = System.nanoTime();

            System.out.println("Linked List Method Time: " + (end - start) + " ns");

            start = System.nanoTime();
            ignoreCasePalindrome(str);
            end = System.nanoTime();

            System.out.println("String Compare Method Time: " + (end - start) + " ns");
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            PalindromeChecker checker = new PalindromeChecker();

            System.out.println("Enter a String:");
            String str = sc.nextLine();

            System.out.println("\nChoose Use Case");
            System.out.println("1 - UC8 Linked List");
            System.out.println("2 - UC9 Recursion");
            System.out.println("3 - UC10 Ignore Case & Space");
            System.out.println("4 - UC11 OOP Service");
            System.out.println("5 - UC12 Strategy Pattern");
            System.out.println("6 - UC13 Performance Comparison");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    if(linkedListPalindrome(str))
                        System.out.println("Palindrome");
                    else
                        System.out.println("Not Palindrome");
                    break;

                case 2:
                    if(checker.recursiveCheck(str,0,str.length()-1))
                        System.out.println("Palindrome");
                    else
                        System.out.println("Not Palindrome");
                    break;

                case 3:
                    if(ignoreCasePalindrome(str))
                        System.out.println("Palindrome");
                    else
                        System.out.println("Not Palindrome");
                    break;

                case 4:
                    if(checker.checkPalindrome(str))
                        System.out.println("Palindrome");
                    else
                        System.out.println("Not Palindrome");
                    break;

                case 5:
                    System.out.println("Choose Strategy: 1.Stack  2.Deque");
                    int s = sc.nextInt();

                    PalindromeStrategy strategy;

                    if(s == 1)
                        strategy = new StackStrategy();
                    else
                        strategy = new DequeStrategy();

                    if(strategy.check(str))
                        System.out.println("Palindrome");
                    else
                        System.out.println("Not Palindrome");

                    break;

                case 6:
                    performanceTest(str);
                    break;

                default:
                    System.out.println("Invalid choice");
            }

            sc.close();
        }
    }
}
