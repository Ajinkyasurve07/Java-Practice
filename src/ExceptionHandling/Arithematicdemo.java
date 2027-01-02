package ExceptionHandling;

import java.util.Scanner;

public class Arithematicdemo {
    static void run(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values x : ");
        int x = sc.nextInt();
        System.out.println("Enter the values y : ");
        int y = sc.nextInt();

        try {
            System.out.println(x/y);
        }catch (ArithmeticException a ){
            System.out.println("Do not Enter 0");
             y = sc.nextInt();
            System.out.println( "Answer :"+x/y);

        }
    }

    void fun(){
        System.out.println("Start the code");
        run();
        System.out.println("End the code");
    }

    public static void main(String[] args) {
        Arithematicdemo arithematicdemo = new Arithematicdemo();
        arithematicdemo.fun();
    }

}
