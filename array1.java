public class array1 {
    public static void main(String[] args){
//        int array[]={1,3,6,7,4,10};
//        for (int i=0;i<array.length;i++)
//        {
//            System.out.println(array[i]);
//        }

             int array[]={1,3,6,7,4,10};
             int sum=0;
             for (int i=0;i<array.length;i++){
                 sum=sum+array[i];
             }
            int avg=sum/array.length;
             System.out.println(sum);
        System.out.println(avg);
    }
}
