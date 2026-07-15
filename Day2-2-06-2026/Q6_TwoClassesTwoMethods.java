class ClassA {
    void methodOne() {
        System.out.println("ClassA.methodOne - statement 1");
        System.out.println("ClassA.methodOne - statement 2");
    }

    void methodTwo() {
        System.out.println("ClassA.methodTwo - statement 1");
        System.out.println("ClassA.methodTwo - statement 2");
    }
}

class ClassB {
    void methodOne() {
        System.out.println("ClassB.methodOne - statement 1");
        System.out.println("ClassB.methodOne - statement 2");
    }

    void methodTwo() {
        System.out.println("ClassB.methodTwo - statement 1");
        System.out.println("ClassB.methodTwo - statement 2");
    }
}

public class Q6_TwoClassesTwoMethods {
    public static void main(String[] args) {
        ClassA a = new ClassA();
        ClassB b = new ClassB();

        a.methodOne();
        a.methodTwo();

        b.methodOne();
        b.methodTwo();
    }
}
