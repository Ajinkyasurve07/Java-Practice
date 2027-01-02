package oop;

interface DemoInterface {

    void fun();
    void run();
}

class Demo1 implements DemoInterface {

    @Override
    public void fun() {
        System.out.println("In fun");
    }

    @Override
    public void run() {
        System.out.println("In run");
    }
}

public class Interdemo {

    public static void main(String[] args) {

        DemoInterface obj = new Demo1();

        obj.fun();
        obj.run();
    }
}