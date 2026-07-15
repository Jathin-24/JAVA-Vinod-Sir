public class Q8_ImplicitExplicitCasting {
    void implicitCasting() {
        int i = 100;
        long l = i; // implicit widening
        float f = i; // implicit widening
        System.out.println("Implicit casting int->long: " + l);
        System.out.println("Implicit casting int->float: " + f);
    }

    void explicitCasting() {
        double d = 123.987;
        int i = (int) d; // explicit narrowing
        long l = (long) d;
        System.out.println("Explicit casting double->int: " + i);
        System.out.println("Explicit casting double->long: " + l);
    }

    public static void main(String[] args) {
        Q8_ImplicitExplicitCasting obj = new Q8_ImplicitExplicitCasting();
        obj.implicitCasting();
        obj.explicitCasting();
    }
}
