class mobile
{
    int battery=50;
    public void mymob(String name,String color, String model, String ram,String rom)
    {
        System.out.println(name+" "+ color+" "+ model+" "+ ram+" "+ rom);
    }
    public void message()
    {
        if (battery <=20)
        {
            System.out.println("low battery please charge");
        } else if (battery <=21 && battery >=80)
        {
            System.out.println("charge is maximum");
        }
        else
        {
            System.out.println("charge is full");
        }
    }
}
public class method7 {
    public static void main(String[] args){
        mobile fan=new mobile();
        fan.mymob("motorola","black","50fusion","228","12");
        fan.message();


    }
}
