// publlic key word used>>>
class outer{
    class inner{
        void demo(){
            System.out.println("hello inner");
        }
    }
}
public class innerclass1 {
    public static void main(String[] args){
        outer o=new outer();
        outer.inner i=o.new inner();
        i.demo();

    }
}
