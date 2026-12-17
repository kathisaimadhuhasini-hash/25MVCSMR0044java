package week4;
class sampath{
    int asset(){
        return 120000;
    }
}
class hasini extends sampath{
    int asset(){
        return 12000000;
    }
}
public class AssetEx {
    public static void main(String[] args) {
        sampath obj=new sampath();
        System.out.println(obj.asset());

        hasini obj1=new hasini();
        System.out.println(obj1.asset());
    }
}
