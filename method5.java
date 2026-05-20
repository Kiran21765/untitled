class car {
    public void nexon(String color,String reg_no)
    {
        System.out.println(color+" "+ reg_no);
    }

        public void shift (String color, String fuel_type)

    {
        System.out.println(color+" "+ fuel_type);
    }

}
public class method5 {
    public static void main(String[] args){
        car obj=new car();
        obj.nexon("Black","KA 01 KL 5629" );
        obj.shift("white" ,"petrol" );
    }
}
