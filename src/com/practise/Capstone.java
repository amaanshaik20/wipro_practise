package com.practise;

import java.util.Scanner;

public class Capstone {
    public static String reversalString(String s) {
        // Trim extra spaces
        s = s.trim();
        
        // Check if the sentence ends with a period
        boolean endsWithPeriod = s.endsWith(".");
        
        // Remove the period before processing
        if (endsWithPeriod) {
            s = s.substring(0, s.length() - 1);
        }

        // Split the sentence into words
        String[] words = s.split("\\s+");

        // Convert first word to lowercase before reversing
        if (words.length > 0) {
            words[0] = words[0].toLowerCase();
        }

        // Reverse the order of words
        StringBuilder reversedSentence = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            reversedSentence.append(words[i]).append(" ");
        }

        // Trim extra space
        String result = reversedSentence.toString().trim();

        // Capitalize only the first letter of the new sentence
        result = result.substring(0, 1).toUpperCase() + result.substring(1);

        // Add the period back
        result += ".";

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        System.out.println(reversalString(s));
        scanner.close();
    }
}
// Non-editable ends here
