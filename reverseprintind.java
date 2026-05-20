import java.util.Scanner;

public class reverseprintind {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        for(int i=n;i>=1;i--)
        {
            for (int j=1;j<=i;j++)
            {
                System.out.print("* ");
//                System.out.print(i+" ");
//                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}


//import java.util.Scanner;
//public class zzzzworkall {
//    public static void main(String[] args) {
//        Scanner sc =new Scanner(System.in);
//        System.out.println("Enter the number");
//        int n=sc.nextInt();
//        for(int i=1;i<=n;i++){
//            for (int j=1;j<=n-i;j++)
//            {
//                System.out.print("  ");
//            }
//            for (int k=1;k<=i;k++)
//            {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}
//
////n  n-i   i


