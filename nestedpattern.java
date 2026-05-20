import java.util.Scanner;
// pattern printing>>>
public class nestedpattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
//        int a=1;
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=i;j++)

            {
              System.out.print("@ ");
//                System.out.print(j+" ");
//                System.out.print(i+" ");
//                System.out.print(a+" ");
//                a++;
            }
            System.out.println();
        }

    }
}
