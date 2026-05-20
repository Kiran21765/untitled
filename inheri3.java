class vehicle {
    String no_whele;
    String fuel_type;

    vehicle(String no_whele, String fuel_type) {
        this.no_whele = no_whele;
        this.fuel_type = fuel_type;
    }

    public void vehdata(){
        System.out.println(no_whele + " " + fuel_type);
    }
}
class bike extends vehicle {
    String color;
    String regno;

   public bike(String no_whele, String fuel_type,String color,String regno){
       super(no_whele,fuel_type);
        this.color=color;
        this.regno=regno;
}
    public void bikedata(){
        System.out.println(color+" "+regno);
    }
}
class rides extends bike
{

     double price;
   public rides(String no_whele,String fuel_type ,String color, String regno ,double price)
    {
        super(no_whele,fuel_type,color,regno);
        this.price=price;
    }
    public void ridersdata(){
        System.out.println(color+" "+regno+"  "+price);
    }
}

public class inheri3 {
    public static void main(String[] args){
        rides obj=new rides("2W","petrol","white","KA01 APJ 6545",209999);
        obj.vehdata();
        obj.bikedata();
        obj.ridersdata();

    }
}
