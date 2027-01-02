package ExceptionHandling;
import java.io.*;

public class Filenotfounddemo {
    public static void main(String[] args) {

        try {
            FileReader file = new FileReader("abc.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
    }
}

