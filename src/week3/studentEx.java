package week3;
class Student{
    int id;
    String name;

    public Student() {
    }

    public Student(int id, String name) {
            this.id = id;
        this.name=name;
    }
    void display(){
        System.out.println(id);
        System.out.println(name);
    }
}

public class studentEx {
    static void main() {
Student obj=new Student();
Student obj1=new Student(1,"akshaya");
obj.display();
obj1.display();
    }
}
