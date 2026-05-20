class dog2
{
    String name;
    String color;
    dog2(String name,String color)
    {
        this.name=name;
        this.color=color;
    }

    public void dog1data()
    {
        System.out.println(name+" "+ color);
    }

}
class babydog extends dog2
{
   String name;
   String color;
   String breed;
   int age;
   babydog(String name,String color,String breed,int age)

   {
      super(name,color);
       this.breed=breed;
       this.age=age;
   }

    public void babydetails ()
    {
        System.out.println(breed+" "+age);
    }
}

public class inheratence2 {
    public static void main(String[] args){
        babydog obj=new babydog("chinnu","black","hybrid",2);
        obj.dog1data();
        obj.babydetails();
    }
}
