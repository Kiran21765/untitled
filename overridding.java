class parent{
    public void demo(){
        System.out.println("parent mobile");
    }
}
class child extends parent{
    public void demo(String a){
        System.out.println("child new mobile" +a);
    }
}
public class overridding {
    public static void main(String[] args){
    child obj = new child();
    obj.demo("\n iphone");
    }
}
