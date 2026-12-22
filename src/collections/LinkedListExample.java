package collections;

import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String>names =new LinkedList<>();

        names.add("Ajinkya");
        names.add("Rahul");
        names.add("Amit");

        System.out.println(names);

        names.addFirst("Rohit");
        names.addLast("Vijay");

        System.out.println(names);

        names.removeFirst();
        names.removeLast();

        System.out.println(names);

    }
}
