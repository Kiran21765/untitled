import java.util.Scanner;

public class multidimarray2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int k = sc.nextInt();
        int l = sc.nextInt();
        int[][] a = new int[k][l];
        int[][] b = new int[k][l];
        int[][] c = new int[k][l];
        System.out.println("Enter the first matrix");
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < l; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the second matrix");
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < l; j++) {
                b[i][j] = sc.nextInt();
            }
        }
        System.out.println("add two matrix");
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < l; j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }

            for (int i = 0; i < k; i++) {
                for (int j = 0; j < l; j++) {
                    System.out.print(c[i][j] + " ");
                }
                System.out.println();
            }

        }
    }

