package week2;
class chatbhandar{
    int puri=10;
    int cutlet=15;
    void cutletmaking(){
        System.out.println(cutlet);
    }
    void purimaking(){
        System.out.println(puri);
    }
}

public class PanipuriExample{
    static void main(String[] args) {
    chatbhandar obj=new chatbhandar();
    obj.cutletmaking();
    obj.purimaking();
    }
}

