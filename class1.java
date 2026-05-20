class person{
    String name="kiran";
    int age=20;
}
class dog{
    String name="puppy";
    String colour="black";
    int age=2;
}
public class class1 {
    public static void main(String[] args){
        person obj=new person();
        dog obj1=new dog();
        System.out.println(obj.name+" "+obj.age);
        System.out.println(obj1.name+" "+ obj1.colour+" "+obj1.age+" years");

    }
}
