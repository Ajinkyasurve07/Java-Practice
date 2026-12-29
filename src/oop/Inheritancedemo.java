package oop;

class Information{

    String name ="Ajinkya";
    String address ="Washim";

   void Info(){
    System.out.println(name);
    System.out.println(address);
}
}
class Anotherinfo extends Information{

    String name ="Ajinkya";
    double salary =400.00;


    void Aanotherinfo(){

        System.out.println(name);
        System.out.println(salary);
    }
}

public class Inheritancedemo {

    public static void main(String[] args) {
        Information imp = new Information();
                imp.Info();

        Anotherinfo inf = new Anotherinfo();
                inf.Aanotherinfo();

    }
}


