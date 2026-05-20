class abc1{
    private String pname="apple";
    private int price=200;
    public String getpname(){
        return pname;
    }
    public int getprice()
    {
        return price;
    }
    public void setpname(String pname){
        this.pname=pname;
    }
    public void setprice(int price) {
        this.price = price;
    }
}

public class enclapulation2 {
    public static void main(String[] args){
        abc1 obj=new abc1();
        System.out.println("old product "+obj.getpname());
        System.out.println("old price "+obj.getprice());
        abc1 obj1=new abc1();
        obj1.setpname("kashmir apple");
        obj1.setprice(500);
        System.out.println("new product "+obj1.getpname());
        System.out.println("new price "+obj1.getprice());
    }

}