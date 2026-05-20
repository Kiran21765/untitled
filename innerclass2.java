// inner class
class outer1{
    private class inner1{
        void demo1(){
            System.out.println("hello private class");
        }
    }
    void fullstack(){
        inner1 i=new inner1();
        i.demo1();
    }
}
public class innerclass2 {
    public static void main(String[] args){
        outer1 n=new outer1();
        n.fullstack();

    }
}
