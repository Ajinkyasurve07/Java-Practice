package collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {
        HashMap<Integer,String>students = new HashMap<>();

        students.put(101,"Ajinkya");
        students.put(102,"Kunal");
        students.put(103,"Harshal");

        System.out.println(students.get(101));

        students.put(102,"Vedant");

        students.remove(103);

        System.out.println(students.containsKey(101));

        for (Map.Entry<Integer,String>entry:students.entrySet()){

            System.out.println(entry.getKey()+":"+entry.getValue());

        }


    }
}
