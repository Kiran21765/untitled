import java.util.Scanner;
public class nested {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a,b,c values:");
        int a=sc.nextInt();  //4
        int b=sc.nextInt();  //12
        int c=sc.nextInt();  //8
        if(a>b){
            if(a>c){
                System.out.println(a+"a is the largest");
            } else{
                System.out.println(c+"c is the largest");
            }

        }
        else {
            if(a>c){
                System.out.println(b+"b is the largest");
            } else {
                System.out.println(c+"c is the largest");
            }
        }

    }
}
