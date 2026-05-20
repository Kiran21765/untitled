/// not working this program

import java.util.Scanner;

public class array6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size");
        int n = sc.nextInt();
        int[] number = new int[n];
        int[] number1=new int[n];
        System.out.println("Enter the array elements");
        for (int i = 0; i < n; i++) {
            number[i] = sc.nextInt();
        }
        for(int i = 0; i < n; i++) {
            number1[i] = sc.nextInt();
        }

        // Copy elements
        for(int i = 0; i < n; i++) {
            number1[i] = number[i];

            System.out.println("Copied array elements are:");
            for(int j = 0; j < n; j++) {
                System.out.print(number[j] + " ");
            }
        }
    }
}

