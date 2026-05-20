//import java.util.Scanner;
//
//public class amstring {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a number");
//        int n = sc.nextInt();
//        while (n > 0) {
//            int d = n % 10;
//            sum = sum + (d * d * d);
//            n = n / 10;
//        }
//        if (temp  == sum)
//            System.out.println("number is amstring");
//    }
//    else
//    {
//        System.out.println("number is not amstring");
//    }
//}

import java.util.Scanner;

public class amstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");

        int n = sc.nextInt();
        int original = n;   // store original number
        int sum = 0;

        while (n > 0) {
            int d = n % 10;
            sum = sum + (d * d * d);
            n = n / 10;
        }

        if (original == sum) {
            System.out.println("Number is Armstrong");
        } else {
            System.out.println("Number is not Armstrong");
        }
    }
}
