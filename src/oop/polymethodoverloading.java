package oop;


class demo{
    void fun(int x){
        System.out.println("In fun");
        System.out.println(x);
    }
    void run(float y){
        System.out.println("In run");
        System.out.println(y);
    }
}
public class polymethodoverloading {
    public static void main(String[] args) {
        demo obj = new demo();
        obj.fun(10);
        obj.run(10f);
    }
}
