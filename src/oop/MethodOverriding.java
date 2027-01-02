
package oop;

class Bank {

    void interestRate() {
        System.out.println("Bank interest rate: 5%");
    }
}

class SBI extends Bank {

    @Override
    void interestRate() {
        System.out.println("SBI interest rate: 7%");
    }
}

class HDFC extends Bank {

    @Override
    void interestRate() {
        System.out.println("HDFC interest rate: 8%");
    }
}

public class MethodOverriding {

    public static void main(String[] args) {

        Bank obj;

        obj = new Bank();
        obj.interestRate();

        obj = new SBI();
        obj.interestRate();

        obj = new HDFC();
        obj.interestRate();
    }
}
