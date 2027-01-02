package oop;

interface payment{
    void pay();

    }
    class Upi implements payment{
        @Override
        public void pay() {
            System.out.println("payment via upi");
        }
    }
    class creditcard implements payment{

        @Override
        public void pay() {
            System.out.println("Payment via creditcard");
        }
    }


public class Abstractionusinginterface {

    public static void main(String[] args) {
        payment payment = new Upi();
        payment.pay();
        payment payment1 = new creditcard();
        payment1.pay();
    }
}
