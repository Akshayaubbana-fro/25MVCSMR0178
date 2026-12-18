package week2;
class chatBandar{
    chatBandar(){
        System.out.println("Constructor is called");
    }
    int puri;
    int Katlet;
    void katletMaking(){
        System.out.println(puri);
    }
    void puriMaking(){
        System.out.println(Katlet);
    }
}
public class panipuriExample {
    public static void main(String[] args) {
        chatBandar obj =new chatBandar();
        obj. puri=10;
        obj. Katlet=20;
        obj.katletMaking();
        obj.puriMaking();


    }
}