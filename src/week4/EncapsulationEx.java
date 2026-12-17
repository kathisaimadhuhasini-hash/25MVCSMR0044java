package week4;
class Student{
     int sid;
     String name;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid>0) {
            this.sid = sid;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
public class EncapsulationEx {
    public static void main(String[] args) {
        Student obj=new Student();
        obj.setSid(-101);
        System.out.println(obj.sid);
    }

}

/*
Encapsulation
Binding data & methods together in an single entity
(to protect data through methods)
keep variables private,
access variables through methods(which are public)
 */