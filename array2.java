import java.util.Scanner;
public class array2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size");
        int n = sc.nextInt();
        int[] number=new int[n];
        System.out.println("Enter the array elements");
        for(int i=0;i<n;i++){
            number[i]=sc.nextInt();
        }
        int max =number[0];
//        for (int i=0;i<n;i++){
//           if (max<number[i]){
//               max=number[i];
        for (int i=0;i<n;i++){
          if (max>number[i]){
               max=number[i];
           }
        }
        System.out.println("this is the max\n" +  max);
    }
}
