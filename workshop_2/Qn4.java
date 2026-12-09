package workshop_2;

public class Qn4 {
    interface Flyable {
        void fly();
    }
    static class Bird implements Flyable {
        public void fly() { System.out.println("Bird flies"); }
    }
    static class Animal {
        void eat() { System.out.println("Animal eats"); }
    }
    static class Eagle extends Animal implements Flyable {
        public void fly() { System.out.println("Eagle flies"); }
    }

    public static void main(String[] args) {
        Eagle e = new Eagle();
        e.eat();
        e.fly();
    }
}