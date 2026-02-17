package com.example.lab2;


public class TextCounter {

    public static int getWordCount(String input) {
        if (input == null || input.trim().isEmpty()) return 0;
        String[] words = input.trim().split("[\\s,.]+");
        return words.length;
    }

    public static int getNumberCount(String input) {
        if (input == null || input.isEmpty()) return 0;
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("\\d+");
        java.util.regex.Matcher matcher = pattern.matcher(input);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    public static int getCharsCount(String input) {
        return (input == null) ? 0 : input.length();
    }

    public static int getSentenceCount(String input) {
        if (input == null || input.trim().isEmpty()) return 0;
        int count = 0;
        for (char c : input.toCharArray()) {
            if (c == '.' || c == '!' || c == '?') {
                count++;
            }
        }
        return (count == 0) ? 1 : count;
    }
}