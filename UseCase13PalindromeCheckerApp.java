/**
 * ===============================================================
 * MAIN CLASS - UseCase13PalindromeCheckerApp
 * ===============================================================
 *
 * Use Case 13: Performance Comparison
 *
 * Description:
 * This class measures the execution time of a palindrome
 * validation algorithm using System.nanoTime().
 *
 * @author Developer
 * @version 13.0
 */

public class UseCase13PalindromeCheckerApp {

    /**
     * Application entry point for UC13.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args) {

        String input = "level";

        // Capture start time
        long startTime = System.nanoTime();

        // Palindrome logic (two-pointer technique)
        int start = 0;
        int end = input.length() - 1;
        boolean isPalindrome = true;

        while (start < end) {

            if (input.charAt(start) != input.charAt(end)) {
                isPalindrome = false;
                break;
            }

            start++;
            end--;
        }

        // Capture end time
        long endTime = System.nanoTime();

        // Calculate execution duration
        long executionTime = endTime - startTime;

        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
        System.out.println("Execution Time : " + executionTime + " ns");
    }
}