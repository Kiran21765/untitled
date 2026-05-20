import java.util.Scanner;

public class forloop1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
//        for (int i=0; i<=n; i++)
//        {
//            System.out.println(i);
//        }
        int f=1;
        for (int i=1; i<=n; i++)
        {
            f=f*i;
        }
        System.out.println(f);
    }

}
