package com.casestudy;
import java.util.HashMap;
import java.util.Scanner;

public class TestLongAndShort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a paragraph:");
        String paragraph = sc.nextLine();

        // 1. Character count
        int charCount = paragraph.length();

        // 2. Word count
        String[] words = paragraph.trim().split("\\s+");
        int wordCount = words.length;

        // 3. Sentence count
        String[] sentences = paragraph.split("[.!?]+");
        int sentenceCount = sentences.length;

        // 4. Character frequency
        HashMap<Character, Integer> freq = new HashMap<>();
        for (char c : paragraph.toCharArray()) {
            if (c != ' ') {
                freq.put(c, freq.getOrDefault(c, 0) + 1);
            }
        }

        // 5. Check word existence
        System.out.println("Enter word to search:");
        String searchWord = sc.nextLine();
        boolean exists = paragraph.contains(searchWord);

        // 6. Longest & shortest word
        String longest = words[0];
        String shortest = words[0];

        for (String word : words) {
            if (word.length() > longest.length()) longest = word;
            if (word.length() < shortest.length()) shortest = word;
        }

        // Output
        System.out.println("Characters: " + charCount);
        System.out.println("Words: " + wordCount);
        System.out.println("Sentences: " + sentenceCount);

        System.out.println("Character Frequency:");
        for (char key : freq.keySet()) {
            System.out.println(key + " : " + freq.get(key));
        }

        System.out.println("Word exists? " + exists);
        System.out.println("Longest word: " + longest);
        System.out.println("Shortest word: " + shortest);
    }
}
