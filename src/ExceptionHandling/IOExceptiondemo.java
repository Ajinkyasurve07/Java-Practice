package ExceptionHandling;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class IOExceptiondemo {

    static void Userinput()throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter cmp : ");
        String cmpname = br.readLine();
        System.out.println("Company name :"+cmpname);

    }
    public static void main(String[] args) throws IOException {
        System.out.println("Start code");
        Userinput();
        System.out.println("End code");
    }
}
