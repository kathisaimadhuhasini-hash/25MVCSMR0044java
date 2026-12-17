package week4;
 class VallabhDad{
     int height(){
         return 6;
     }

 }
 class Vallabh extends VallabhDad{
     int height(){
         return 7;
     }



 }

public class InheritanceEx {
    public static void main(String[] args) {
        Vallabh obj=new Vallabh();
        obj.height();
        System.out.println(obj.height());

    }
}
/*
Inheritance
acquiring properties & methods from 1 class to another class

total 5
Multi level
Hierarchial
java doesnt support Multiple & hybrid
 */
