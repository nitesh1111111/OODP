package workshop_2;

public class Qn5 {
    static class Animal {
        Animal() { System.out.println("Animal created"); }
    }
    static class Dog extends Animal {
        Dog() {
            super();
            System.out.println("Dog created");
        }
    }

    public static void main(String[] args) {
        Dog d = new Dog();
    }
}