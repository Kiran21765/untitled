import java.util.Scanner;

public class array5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size");
        int n = sc.nextInt();
        int[] number = new int[n];
        System.out.println("Enter the array elements");
        for (int i = 0; i < n; i++) {
            number[i] = sc.nextInt();
        }
        System.out.println(" duplicate elements are>>");
        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {
                if (number[i] == number[j]) {
                    System.out.println(number[i]);
                }
            }
        }
    }
}
// copy array elements to another array