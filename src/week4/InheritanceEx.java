package week4;

class AkshayaDad {
    int height(){
        return  500;
    }

}
class Akshaya extends AkshayaDad{
    int height(){
        return  490;
    }

}
public class InheritanceEx {
    static void main() {

        Akshaya obj = new Akshaya();
        System.out.println(obj.height());

    }
}
/*
Inheritance
acquaring properties & methods from 1 class to another class

total5
Single
Multi Level
Hierarchial

java dosent support multiple & Hybrid
 */