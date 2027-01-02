package ExceptionHandling;

public class Interrupteddemo {
    public static void main(String[] args) {

        try {
            Thread.currentThread().interrupt();

            Thread.sleep(2000);

        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }
    }
}
