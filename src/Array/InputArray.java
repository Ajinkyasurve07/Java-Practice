package Array;

import java.util.Scanner;

public class InputArray {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter the size of Array");
            int aarsize=sc.nextInt();

            int arr[] = new int[aarsize];

            System.out.println("Enter the data");

            for (int i=0;i<aarsize;i++) {
                arr[i]= sc.nextInt();
            }
            System.out.println("Array :");
            for (int i=0;i<aarsize;i++) {
                System.out.println(aarsize);
                System.out.println(arr[i]);

            }


        }
    }


