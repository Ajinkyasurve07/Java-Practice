package oop;

abstract class parent2{

    parent2(){
        System.out.println("parent constructor");
    }
    void career(){
        System.out.println("Engineering");
    }
    abstract void marry();

}
class child2 extends parent2 {
    child2() {
        System.out.println("child constructor");
    }

    @Override
    void marry() {
        System.out.println("Disha");
    }
}

public class Abstractdemo1 {
    public static void main(String[] args) {
        parent2 p2 = new child2();
        p2.career();
        p2.marry();
    }


}
