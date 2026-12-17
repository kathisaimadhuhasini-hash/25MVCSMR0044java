package week3.Stringtut;

public class StringEx {
    public static void main(String[] args) {
        String s = "sai";
        s.concat("hasini");
        System.out.println(s);
        String a = new String("madhu");
        System.out.println(a);

        String s1 = "sai";
        String a1 = new String("sai");
        System.out.println(s1.equals(a1));
        System.out.println(s==a);




    }
}
//string is immuat6ble ,it creates new object
//2 ways to create object
//1)string literal
//2)new keyword
//==checks addess refernces
//.equals checks content value
