package com.labs;
/*Even number rows → Reverse the row
(Row index 0, 2, 4...)

Odd number rows → Double the values
(Row index 1, 3, 5...)

Diagonal elements → Square the value*/

public class MatrixProblem {

    public static void main(String[] args) {

        int[][] a = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        int n = a.length;

        // Step 1: Double odd rows
        for(int i=0;i<n;i++){
            if(i%2!=0){
                for(int j=0;j<n;j++){
                    a[i][j] = a[i][j] * 2;
                }
            }
        }

        // Step 2: Reverse even rows
        for(int i=0;i<n;i++){
            if(i%2==0){
                for(int j=0;j<n/2;j++){
                    int temp = a[i][j];
                    a[i][j] = a[i][n-1-j];
                    a[i][n-1-j] = temp;
                }
            }
        }

        // Step 3: Square diagonal
        for(int i=0;i<n;i++){
            a[i][i] = a[i][i] * a[i][i];
        }

        // Print matrix
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
}
