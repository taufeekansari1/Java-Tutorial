package OOPS;

public class Polymorphism {
    public static void main(String[] args) {
        A a = new B();
        a.fun();

    }
}

// static --> they belong to class  and not to objects.
// private methods cannot be overridden
//final methods cannot be overridden
class A {
    static void fun() {
        System.out.println("Hello");
    }
}

class B extends A {
    static void fun() {
        System.out.println("Bye");
    }
}
