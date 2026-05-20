class dog1
{
  public String name;
  public String color;
 public String breed;
  public int age;
  dog1(String name,String color,String breed,int age)
  {
      this.name=name;
      this.color=color;
      this.breed=breed;
      this.age=age;
  }

}
public class constructor3 {
    public static void main(String[] args){
        dog1 obj=new dog1("chinnu","brown","hybread",2);
        System.out.println(obj.name+"\n "+obj.color+"\n"+obj.breed+"\n"+obj.age+  "years old");
    }
}
