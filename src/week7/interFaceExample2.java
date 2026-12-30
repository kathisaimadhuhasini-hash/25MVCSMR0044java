package week7;
interface Payment{
    void pay();
}
class UPI implements Payment{

    @Override
    public void pay() {
        System.out.println("UPI payment");
    }
}
class Cash implements Payment{

    @Override
    public void pay() {
        System.out.println("cash payment");
    }
}
public class interFaceExample2 {
    public static void main() {
        Payment obj1=new Cash();
        Payment obj2=new UPI();
        obj1.pay();
        obj2.pay();

    }

}
