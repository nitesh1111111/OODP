package workshop_2;

public class Qn3 {
    static class Animal {
        void sound() { System.out.println("Animal sound"); }
    }
    static class Dog extends Animal {
        @Override
        void sound() { System.out.println("Bark"); }
    }
    static class Cat extends Animal {
        @Override
        void sound() { System.out.println("Meow"); }
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        d.sound();
        c.sound();
    }
}