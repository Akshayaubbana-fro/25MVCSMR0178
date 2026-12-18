package week4;
class GrandMother {
    void chubby(){
        System.out.println("chubbiness");
    }
}
class Mother extends GrandMother{

}
class charan extends Mother{
    void chubby(){
        System.out.println("more chubbiness");
    }

}
public class FamilyEx {
    static void main() {
        charan obj = new charan();
        obj.chubby();

    }
}
