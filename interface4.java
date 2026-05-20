//interface fruits
//{
//    default void apple(){
//        System.out.println("this is apple");
//    }
//    static void mango(){
//        System.out.println("this is mango");
//    }
//}
//class fruits1 implements fruits{
//
//}
//public class interface4 {
//    public static void main(String[] args){
//        fruits a=new fruits1();
//        a.apple();
//        fruits.mango();
//    }
//}

interface fruits2{
    void apple (String color,int price);
    void mango (String variety,int price);
}
class fruits4 implements fruits2{
    @Override
    public void apple(String color, int price) {
        System.out.println(color+"  "+price);
    }

    @Override
    public void mango(String variety, int price) {
        System.out.println(variety+"  "+price);
    }
}

public class interface4 {
    public static void main(String[] args){
      fruits4 a=new fruits4();
      a.apple("red ,green",220);
      a.mango("bangalore , srinivaspura",200);
    }
}
