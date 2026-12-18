package week5;

class FrootiDad {

    void laddu() {
        System.out.println("FrootiDad Won");
    }
}

class Frooti extends FrootiDad{
    void laddu() {
        System.out.println("Frooti Won");
    }
    void jumka() {
        System.out.println("lakme jumka");
    }

}
public class RuntimePolymorphismEx {
    static void main() {
//          FrootiDad obj1 = new FrootiDad();
//          Frooti obj2 = new Frooti();
        FrootiDad obj = new Frooti();
        obj.laddu();
        Frooti obj3 = new Frooti();
        obj3.jumka();
    }
}
/*
FrootiDad obj = new Frooti();
reference        actual object

 */
