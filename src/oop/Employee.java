package oop;

public class Employee extends Person {

    int empId;

    public static void main(String[] args) {
        Employee e = new Employee();
        e.name = "Kushal";
        e.empId = 101;

        e.speak(); // from Person
        System.out.println(e.name);
        System.out.println(e.empId);
    }
}
