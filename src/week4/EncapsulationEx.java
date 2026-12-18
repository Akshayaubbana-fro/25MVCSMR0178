package week4;

class Student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid > 0){
            this.sid = sid;
        }
    }


    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

public class EncapsulationEx {
    static void main() {

        Student obj = new Student();
        obj.sid = -101;
        obj.sname = "Akshaya";

        System.out.println(obj.sid);
        System.out.println(obj.sname);
    }

    }

}
/*
Encapsulation
Binding data & methods together in an single entity
(to protect data through methods)

keep variables private
access variable through methods(public)
 */