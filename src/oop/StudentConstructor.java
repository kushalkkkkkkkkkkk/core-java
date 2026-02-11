package oop;

public class StudentConstructor {

    String name;
    int age;
    StudentConstructor(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println(name + " " + age);
    }

    public static void main(String[] args) {
        StudentConstructor s1 = new StudentConstructor("Ram", 20);
        StudentConstructor s2 = new StudentConstructor("Kushal", 21);

        s1.display();
        s2.display();
    }
}
