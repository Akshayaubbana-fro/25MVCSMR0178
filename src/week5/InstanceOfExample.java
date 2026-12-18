package week5;
class Ammamma {

}
class Amma extends Ammamma{

}
class Son extends Amma{

}

public class InstanceOfExample {
    static void main() {
        Son obj = new Son();

        System.out.println(obj instanceof Son);
        System.out.println(obj instanceof Ammamma);
        System.out.println(obj instanceof Amma);

        Ammamma obj1 = new Amma();

        System.out.println(obj instanceof Son);
        System.out.println(obj instanceof Ammamma);
        System.out.println(obj instanceof Amma);

    }
}
/*
instance of is an operator used to check whether an object belongs to a
particular class, subclass ,or implements a particular interface.

instance of checks the actual object type
not just the reference variable type.
 */