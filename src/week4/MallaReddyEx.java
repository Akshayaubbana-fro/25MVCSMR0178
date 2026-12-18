package week4;

class MallaReddy {
    int id;
    String name;

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MallaReddy(int id, String name) {
        this.id = id;
        this.name = name;
    }
}


public class MallaReddyEx {
    static void main() {
        MallaReddy obj = new MallaReddy(178,"Akshaya");
        System.out.println(obj.getId());
        System.out.println(obj.getName());
    }
}
