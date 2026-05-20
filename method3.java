import java.util.Scanner;
class car1
{
    int speed =20;
    public void carspeed(int m)
    {
        speed=speed+m;
        System.out.println("Speed of car is" +speed+"km/h");
    }
}

public class method3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value>>>");
        int n = sc.nextInt();
        car1 jaga=new car1();
        jaga.carspeed(n);
    }
}