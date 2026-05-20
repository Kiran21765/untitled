class car2
{
    String color;
    int price;
    car2(String color,int price){
        this.color=color;
        this.price=price;
    }
    public void cardata(){
        System.out.println(color+" "+price);
    }

}
class BMW extends car2
{
    String color;
    int milage;
    BMW(String color,int milage){
        super(color,milage);

    }
    public void bmwdata(){
        System.out.println("this is bmw");
    }
}
class AUDI extends car2
{
    String color;
    int milage;
    AUDI(String color,int milage){
        super(color,milage);
    }
    public void audidata(){
        System.out.println("this is audi");
    }
}
public class hierarchi {
    public static void main(String[] args){
        car2 obj=new car2("black",200000);
        obj.cardata();
        AUDI obj1=new AUDI("white",20);
        obj.cardata();
        obj1.audidata();


    }
}
