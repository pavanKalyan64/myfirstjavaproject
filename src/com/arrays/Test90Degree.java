package com.arrays;

public class Test90Degree {

    public static void main(String[] args) {

        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("Original Matrix");

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {

                System.out.print(arr[i][j] + " ");
             
                
                
            }

            System.out.println();
        }

        // Transpose
        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr[i].length; j++) {

                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {

                System.out.print(arr[i][j] + " ");
             
                
                
            }

            System.out.println();
        }

        // Reverse each row
        for (int i = 0; i < arr.length; i++) {

            int start = 0;
            int end = arr[i].length - 1;

            while (start < end) {

                int temp = arr[i][start];
                arr[i][start] = arr[i][end];
                arr[i][end] = temp;

                start++;
                end--;
            }
            
        }
       
        

        System.out.println("\n90 Degree Clockwise Rotation");

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {

                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }
}