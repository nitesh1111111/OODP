package workshop_2;

public class Qn10 {
    interface Swimable {
        void swim();
    }
    interface Flyable {
        void fly();
    }
    static class Duck implements Swimable, Flyable {
        public void swim() { System.out.println("Duck swims"); }
        public void fly() { System.out.println("Duck flies"); }
    }

    public static void main(String[] args) {
        Duck d = new Duck();
        d.swim();
        d.fly();
    }
}