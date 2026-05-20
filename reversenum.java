import java.util.Scanner;
public class reversenum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number");
        int n= sc.nextInt();
        int tem=n;//123
        int rev=0;
        while (n!=0)
        {
            int m=n%10;
            rev=rev*10+m;
            n=n/10;
        }
        if(tem == rev)
        {
            System.out.println("it is palindrome");
        }
        else{
            System.out.println(" it is not palindrome");
        }

     System.out.println("rev is "+rev);
    }
}
