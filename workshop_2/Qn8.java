package workshop_2;

public class Qn8 {
    static abstract class Appliance {
        void turnOn() { System.out.println("Appliance turned on"); }
        abstract void operate();
    }
    static class WashingMachine extends Appliance {
        void operate() { System.out.println("Washing machine is washing"); }
    }

    public static void main(String[] args) {
        WashingMachine w = new WashingMachine();
        w.turnOn();
        w.operate();
    }
}