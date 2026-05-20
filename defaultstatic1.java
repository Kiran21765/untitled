//default and static methods
//lambda expression
// functional interface
//foreach
//steam api
//date and time
interface i
{
    default void java(){
        System.out.println("java");
    }
    static void python(){
        System.out.println("kiran");
    }
}
class j implements i
{

}
public class defaultstatic1 {
    public static void main(String[] args){
         j n=new j ();
        n.java();
        i.python();
    }
}
