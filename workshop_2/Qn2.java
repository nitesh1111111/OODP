package workshop_2;

public class Qn2 {
    static class Person {
        void displayInfo() { System.out.println("Person info"); }
    }
    static class Employee extends Person {
        void displayRole() { System.out.println("Employee role"); }
    }
    static class Manager extends Employee {
        void displayDepartment() { System.out.println("Manager department"); }
    }

    public static void main(String[] args) {
        Manager m = new Manager();
        m.displayInfo();
        m.displayRole();
        m.displayDepartment();
    }
}