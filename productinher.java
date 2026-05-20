class product
{
    String name;
    double price;
    product(String name,double price){
        this.name=name;
        this.price=price;

    }
    public double baseprice() {
        return price;
    }
}
class electronics extends product
{
    electronics(String name,double price){
        super(name,price);

    }
    public void mprice(){
        System.out.println(price*0.15);

    }
}
class fashion extends product
{
    fashion(String name, double price){
        super(name, price);

    }
    public void finalprice(){
        System.out.println(price*0.2);
    }
}
public class productinher {
    public static void main (String[] args){
        electronics e = new electronics("Laptop", 50000);
        e.mprice();

        fashion e1=new fashion("shoee",2000);
        e1.finalprice();


    }
}
