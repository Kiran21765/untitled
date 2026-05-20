import java.util.Scanner;

public class dowhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int i=0;
        do
        {
            System.out.println(i);
            i++;
        }while(i<=n);
//        int f=1;
//        for (int i=1; i<=3;i++)
//        {
//            f*=1;
//            System.out.println(f);
//        }
    }
}
