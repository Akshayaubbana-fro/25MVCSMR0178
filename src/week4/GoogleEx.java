package week4;

class GoogleAccount{
    int id;
    String pwd;

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }

    public int getId() {
        return id;
    }
}

public class GoogleEx {
    static void main() {

        GoogleAccount obj = new GoogleAccount(101, "frooti");

        System.out.println(obj.getId());



    }
}
