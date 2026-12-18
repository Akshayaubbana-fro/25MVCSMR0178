//package week3;
//
//public class StringExample1{
//    public static void main(String[] args) {
//        String a="sai";
//        String b=new String("sai");
//        System.out.println(b);
//    }
//}

/*
string is immutable ,it creates new object
2 ways to create object
1) string literal
2)new keyword

==checks address reference
.equal checks content value
*/
package week3;
public class StringExample1 {
    public static void main(String[] args) {
        String a =new String("sai");
        String b =new String("sai");
        System.out.println(a==b);
        System.out.println(a.equals(b));
    }
}