package constructor;


    class Student {

        private int id;
        private String name;
        private int age;

        // No-argument constructor
        Student() {
            this(0, "Unknown", 0);
        }

        // Parameterized constructor
        Student(int id, String name) {
            this(id, name, 0);
        }

        // Parameterized constructor
        Student(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        // Copy constructor
        Student(Student student) {
            this(student.id, student.name, student.age);
        }

        // Display student details
        void display() {
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("----------------");
        }
    }

    public class ConstructorDemo {

        public static void main(String[] args) {

            Student s1 = new Student();

            Student s2 = new Student(101, "Rahul");

            Student s3 = new Student(102, "Ajinkya", 23);

            Student s4 = new Student(s3);

            s1.display();
            s2.display();
            s3.display();
            s4.display();
        }
    }


