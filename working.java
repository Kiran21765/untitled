class vehicle1 {
    String no_whele;
    String fuel_type;

    vehicle1(String no_whele, String fuel_type) {
        this.no_whele = no_whele;
        this.fuel_type = fuel_type;
    }

    public void vehicledata() {
        System.out.println( no_whele + "  " + fuel_type);
    }
}

class bike2 extends vehicle1 {
    String color;
    int price;

    bike2(String no_whele, String fuel_type, String color, int price) {
        super(no_whele, fuel_type);   // calling parent constructor
        this.color = color;
        this.price = price;
    }

    public void bikedata() {
        System.out.println( color + "  " + price);
    }
}

class rides1 extends bike2{

    rides1(String no_whele, String fuel_type, String color, int price) {
        super(no_whele, fuel_type, color,price);
    }

    public void ridersdata() {
        System.out.println( color + ", " + price);
    }
}

public class working {
    public static void main(String[] args) {

        rides1 obj = new rides1("2", "Petrol", "Black", 90000);

        obj.vehicledata();
        obj.bikedata();
        obj.ridersdata();
    }
}