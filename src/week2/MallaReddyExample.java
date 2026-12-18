package week2;
class vishwa{
    int students;
    int teacher;

    void teaching(){
        System.out.println(teacher);
    }
}
public class MallaReddyExample {
    public static void main(String[] args) {
        vishwa college =new vishwa();
        college.teacher =55;
        college.teaching();
    }
}