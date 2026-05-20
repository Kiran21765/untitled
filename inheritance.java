class A
{
    public void java()
    {
        System.out.println("java developers");
    }
}
class B extends A
{
    public void react() {
        System.out.println("react developers");
    }
}
public class inheritance {
    public static void main(String[] args){
     B obj=new B ();
     obj.java();
     obj.react();
    }

}
