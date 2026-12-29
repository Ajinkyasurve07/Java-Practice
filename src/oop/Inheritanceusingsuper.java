package oop;

class parent1 {
    int x =10;

void parent1(){
    System.out.println("parent Constructor");
}
}

class child1 extends parent1{
    int x =20;
    child1(){
        System.out.println("In Child Constructor");

    }
    void dischild(){
        System.out.println(x);
        System.out.println(super.x);
    }
}

public class Inheritanceusingsuper {
    public static void main(String[] args) {
        child1 obj = new child1();
        obj.dischild();

    }
}
