class demo{
    String name = "kiran";
    public void person()
    {
        System.out.println("hello person");
    }
}
public class method1 {
    public static void main(String[] args){
     demo obj=new demo();
     System.out.println(obj.name);
     obj.person();
    }
}
