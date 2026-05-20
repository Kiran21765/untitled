abstract class demon{
    abstract void message(String m);
    void success(){
        System.out.println("data updated successfully");
    }
}
class demon1 extends demon{
    public void message (String m){
        System.out.println(m+"  message sent");
    }
}
public class abstract2 {
    public static void main(String[] args) {
        demon1 a=new demon1();
        a.success();
        a.message("hello");
    }
}
/* bank class abb
trans id
amount
display() method abstract
 success
 class store name
 trans id
 amount
 class refund

 */