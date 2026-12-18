package week1;

public class gcd {
    public static void main(String[] args) {
        int a=30;
        int b=20;
        int temp=b;
        b=a%b;
        a=temp;
        System.out.println(a);
        System.out.println(b);
    }
}