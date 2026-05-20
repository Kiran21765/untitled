abstract class demo25
{
    abstract void java();
    abstract void display();
    void js()
    {
        System.out.println("hello js");
    }
}
 class ani extends demo25{
     public void java(){
        System.out.println("hello java");
    }
    public void display(){
        System.out.println("hello react");
    }
}
public class abstract1 {
    public static void main(String[] args) {
        ani obj =new ani();
        obj.java();
        obj.display();
        obj.js();

    }
}
