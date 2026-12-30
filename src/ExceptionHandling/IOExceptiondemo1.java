package ExceptionHandling;

import java.io.*;

public class IOExceptiondemo1 {
    public static void main(String[] args) {

        try {
            throw new IOException("Input/output failed");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

