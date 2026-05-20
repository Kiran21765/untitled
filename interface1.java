interface A2 {
    //    void react();
//    void java();
    default void person(String name, int age) {
        System.out.println(name + " " + age);
    }

    static void dog1(String color) {
        System.out.println(color);
    }
}
class B2 implements A2
{
//    public void react(){
//        System.out.println("hello react");
//    }
//    public void java(){
//        System.out.println("hello java");

//    }
}
public class interface1 {
    public static void main(String[] args){
//        A2 a=new B2();
//        a.react();
//        a.java();
        B2 m=new B2();
        m.person("kiran",20);
        A2.dog1("black");

    }
}
