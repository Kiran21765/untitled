class icic
{
    public double intrest() {
        return 9.5;
    }
}
class vehiclelone extends icic
{
    public double intrest()
    {
        return 7.5;
    }
}
class  education extends icic
{
    public double intrest()
    {
        return 12.5;
    }
}
class  home extends icic
{
    public double intrest()
    {
        return 4.5;
    }
}
public class overriddind2 {
    public static void main (String[] args){
        vehiclelone a = new vehiclelone();
        education b = new education();
        home c = new home();
        System.out.println(" interest of vehicle  loan is \n"+ a.intrest());
        System.out.println(" interest of education loan is \n"+ b.intrest());
        System.out.println("interest of home loan is \n"+ c.intrest());


    }
}
