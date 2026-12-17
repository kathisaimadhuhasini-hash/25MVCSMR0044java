package week5;
class HasiniDad{
    void laddu(){
        System.out.println("HasiniDad won");
    }

}
class Hasini extends HasiniDad{
    void laddu(){
        System.out.println("Hasini won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }

}
public class RuntimePolymorphismEx {
    public static void main(String[] args) {
         //HasiniDad obj1=new HasiniDad();
         Hasini obj2=new Hasini();
          HasiniDad obj=new Hasini();
          obj.laddu();
          obj2.jumka();

    }
}
/*
  HasiniDad obj=new Hasini();
  reference      actual object
 */