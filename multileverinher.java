class animal
{
    String color;
    animal(String color){
        this.color=color;
    }
    public void anidata(){
        System.out.println(color);
    }
}
class animal1 extends animal
{
   String name;
   int age;
   animal1(String color,String name,int age){
       super(color);
       this.name=name;
       this.age=age;
   }
    public void ani1data(){
       System.out.println(color+" "+ name+" "+ age);
    }
}
class animal2 extends animal1
{
    String breed;
    animal2(String color,String name,int age,String breed){
        super(color,name,age);
        this.breed=breed;
    }
    public void ani2data(){
        System.out.println(color+" "+ name+" "+ age+" "+breed);
    }
}
public class multileverinher {
    public static void main(String[] args){
        animal2 obj=new animal2("brown","chinnu",2 ,"hybred");
        obj.ani2data();

    }
}
