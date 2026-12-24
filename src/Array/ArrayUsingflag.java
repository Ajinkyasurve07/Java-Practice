package Array;

import java.util.Scanner;

public class ArrayUsingflag {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter the size of Array");
            int aarsize = sc.nextInt();

            int arr[] = new int[aarsize];

            System.out.println("Enter the data");

            for (int i = 0; i < aarsize; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.println("Enter the element to Search");
            int num = sc.nextInt();
            boolean flag = false; //Flag is a Variable use to remember whether something happened or not
            for (int i =0;i<aarsize;i++){

                if (num == arr[i]){
                    flag = true;
                    break;

                }
            }
            if (flag = false){
                System.out.println("Not Present");
            }else {
                System.out.println("Present");
            }
            sc.close();
        }
    }


