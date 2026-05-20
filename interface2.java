interface parent2
{
    void parentdemo(String color);
}
interface child1 extends parent2{
    void childdemo(float height);
}
//class baby implements child1{
class baby implements child1,parent2{
    public void parentdemo(String color) {
       System.out.println(color);
    }
    public void childdemo(float height){
        System.out.println(height);
    }
}
public class interface2 {
    public static void main(String[] args){
        baby a=new baby();
        a.parentdemo("brown");
        a.childdemo(5.6f);
    }
}
