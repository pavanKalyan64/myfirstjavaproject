package com.patterns;

public class ButterFly {

    public static void main(String[] args) {

        int star = 1;
        int space = 8;

        for (int i = 1; i <= 9; i++) {

            // Left Stars
            for (int a = 1; a <= star; a++) {
                System.out.print("*");
            }

            // Spaces
            for (int b = 1; b <= space; b++) {
                System.out.print(" ");
            }

            // Right Stars
            for (int c = 1; c <= star; c++) {   // ✅ corrected here
                System.out.print("*");
            }

            System.out.println();  // ✅ Move to next line

            if (i < 5) {           // 5 is middle line for 9 rows
                star++;
                space -= 2;
            } else {
                star--;
                space += 2;
            }
        }
    }
}