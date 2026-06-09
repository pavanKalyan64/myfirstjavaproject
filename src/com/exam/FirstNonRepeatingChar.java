package com.exam;

public class FirstNonRepeatingChar {

    public static void main(String[] args) {

        String str = "swiss";
        char result = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            int firstIndex = str.indexOf(ch);
            int lastIndex = str.lastIndexOf(ch);

            if (firstIndex == lastIndex) {
                result = ch;
                break;
            }
        }

        if (result != 0) {
            System.out.println("First non-repeating character: " + result);
        } else {
            System.out.println("No non-repeating character found");
        }
    }
}
