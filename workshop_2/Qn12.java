package workshop_2;

public class Qn12 {
    interface A {
        default void show() { System.out.println("A show"); }
    }
    interface B {
        default void show() { System.out.println("B show"); }
    }
    static class C implements A, B {
        @Override
        public void show() {
            A.super.show();
            B.super.show();
        }
    }

    public static void main(String[] args) {
        C c = new C();
        c.show();
    }
}