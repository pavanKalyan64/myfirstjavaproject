package com.casestudy;


class NumberThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Number: " + i);
        }
    }
}

class AlphabetThread extends Thread {
    public void run() {
        for (char ch = 'A'; ch <= 'E'; ch++) {
            System.out.println("Alphabet: " + ch);
        }
    }
}

class SpecialCharThread extends Thread {
    public void run() {
        char[] ch = {'@', '#', '$', '%', '&'};
        for (char c : ch) {
            System.out.println("Special Char: " + c);
        }
    }
}

public class MultiThreadDemo {
    public static void main(String[] args) {
        NumberThread t1 = new NumberThread();
        AlphabetThread t2 = new AlphabetThread();
        SpecialCharThread t3 = new SpecialCharThread();

        t1.start();
        t2.start();
        t3.start();
    }
}
