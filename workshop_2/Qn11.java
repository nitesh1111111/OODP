package workshop_2;

public class Qn11 {
    interface Readable {
        void read();
    }
    interface Writable {
        void write();
    }
    static class Book implements Readable, Writable {
        public void read() { System.out.println("Reading book"); }
        public void write() { System.out.println("Writing book"); }
    }

    public static void main(String[] args) {
        Book b = new Book();
        b.read();
        b.write();
    }
}