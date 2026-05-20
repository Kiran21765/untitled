//method inner class >>>>>method inside the class
//this class will work in only  one method
class a{
    void demo(){
        class b{
            void remo1(){
                System.out.println("hello inner classs");
            }
        }
        b obj=new b();
        obj.remo1();
    }
}
public class methodlocal {
    public static void main(String[] args){
        a n=new a();
        n.demo();
    }
}