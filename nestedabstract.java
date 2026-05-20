// atnomas class in abstract class
abstract class atnomas{
    abstract void mess();
}
public class nestedabstract {
    public static void main(String[] args) {
        atnomas m=new atnomas()
        {
           public void mess(){
               System.out.println("hello java");
           }
        };
        m.mess();
    }
}
