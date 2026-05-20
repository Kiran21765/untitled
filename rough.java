class mobile1
{
        int batttery=50;

    public void mymob1(String name,String color,String model,String ram){
        System.out.println(name+" \n"+color+" \n"+model+"\n"+ram);
    }
    public void message(){
        if (batttery<=20){
            System.out.println("battery is low");
        } else if (batttery<=21 || batttery>=80) {
            System.out.println("battery is maximum");
        }
        else {
            System.out.println("battery is full");
        }

    }
}

public class rough {
    public static void main(String[] args) {
        mobile1 obj = new mobile1();
        obj.mymob1("1+","black","5565","228");
        obj.message();

    }
}

