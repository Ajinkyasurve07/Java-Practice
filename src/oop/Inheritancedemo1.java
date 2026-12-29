package oop;


// NOTE :- Constructor are not inherited in java but child class constructor call the parent class constructor
class parent{
    parent(){
        System.out.println("In parent Constructor");
    }
}
class child extends parent{
    child(){
        System.out.println("In child constructor");
    }
}
public class Inheritancedemo1 {
    public static void main(String[] args) {
        parent p = new parent();
        child c  = new child();
    }
}
