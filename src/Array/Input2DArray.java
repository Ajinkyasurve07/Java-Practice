package Array;

import java.util.Scanner;

public class Input2DArray {


        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter Rows and Columns");
            int row=sc.nextInt();
            int col=sc.nextInt();

            int arr[][] = new int[row][col];

            System.out.println("Enter the data");

            for (int i=0;i<row;i++) {

                for (int j=0;j<col;j++) {

                    arr[i][j] = sc.nextInt();
                }
            }
            System.out.println("Array Data :");
            for (int i=0;i<row;i++) {

            for (int j=0;j<col;j++) {
                System.out.println(arr[i][j]);

            }
                System.out.println();
            }
        }
    }



