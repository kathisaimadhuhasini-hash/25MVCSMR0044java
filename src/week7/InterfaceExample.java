package week7;

import java.sql.SQLOutput;

interface Flyable {
    void fly();
}
class Robo implements Flyable{

    @Override
    public void fly() {
        System.out.println("Robo can fly");
    }
}
class PakshiRaja implements Flyable{

    @Override
    public void fly() {
        System.out.println("PakshiRaja can fly");

    }
}
public class InterfaceExample {
    public static void main(String[] args) {
        Flyable obj1=new Robo();
        Flyable obj2=new PakshiRaja();
        obj1.fly();
        obj2.fly();

    }
}
//can do