import java.util.Scanner;
public class while2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n= sc.nextInt();
//        int i=1;
//        int sum=0;
//        while(i<=n)
//        {
//            sum=sum+i;
//            i++;
//        }
//        System.out.println(("sum is "+sum));
//        int avg=sum/n;
//        System.out.println(avg);

        int count=0;
        while (n!=0)
        {
           n=n/10;
           count++;
        }
        System.out.println(count);
    }

}
