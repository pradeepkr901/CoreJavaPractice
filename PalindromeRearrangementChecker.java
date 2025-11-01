package com.point;

import java.util.HashMap;

public class PalindromeRearrangementChecker {

    public static boolean canFormPalindrome(String str) {
        HashMap<Character, Integer> freq = new HashMap<>();
        int len=str.length();
        // Count frequency of each character
        for (int i=0;i<len;i++) {
            freq.put(str.charAt(i), freq.getOrDefault(str.charAt(i), 0) + 1);
        }

        int oddCount = 0;

        // Count how many characters have odd frequencies
        for (int count : freq.values()) {
            if (count % 2 != 0) {
                oddCount++;
            }
        }

        // Rule: at most one odd count is allowed
        return oddCount <= 1;
    }

    public static void main(String[] args) {
        String s1 = "bangalore";
        String s2 = "abdybayd";

        System.out.println("String: " + s1 + " → Can form palindrome? " + canFormPalindrome(s1));
        System.out.println("String: " + s2 + " → Can form palindrome? " + canFormPalindrome(s2));
    }
}

