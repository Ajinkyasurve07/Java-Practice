package collections;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {

        ArrayList<String>students = new ArrayList<>();

        students.add("Ajinkya");
        students.add("rahul");
        students.add("Amit");
        students.add("Rohit");
        students.add("Vijay");

        students.remove("Amit");

        students.set(1,"Akash");

        System.out.println(students.contains("Ajinkya"));

        for (String name : students){
            System.out.println(name);
        }
        System.out.println("Total students:"+students.size());


    }

}
