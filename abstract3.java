abstract class  abank{
    String trans_id;
    int amount;
    abank(String trans_id,int amount){
        this .trans_id=trans_id;
        this.amount=amount;
    }
    abstract void display();
    void success(){
        System.out.println(trans_id+"  "+ amount);
    }
}
class store extends abank{
    String name;
    store(String name,String trans_id,int amount){
        super(trans_id,amount);
        this.name=name;
    }
    public void display(){
        System.out.println(trans_id+"  "+ amount+"  "+ name);
    }
}
class refund extends abank{
    String reason;
    refund( String reason,String trans_id,int amount){
        super(trans_id,amount);
        this.reason=reason;
    }
    public void display(){
        System.out.println(trans_id+"  "+ amount+"  "+ reason);
    }
}
public class abstract3 {
    public static void main(String[] args) {
        store a=new store("zepto","gvd53266rtgh",1000);
        refund a1=new refund("it is damage","abcd1234qwe",200);
        a.display();
        a.success();
        a1.success();
        a1.display();


    }
}
