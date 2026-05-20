public class controlststment {
    public static void main(String[] args){
//        for ( int i=0; i<10; i++) {
//            if (i == 4) {
//                continue;
//            }
//            System.out.println(i);
//        }
        int i=1;
        while (i<=10)
        {
            if(i==5)
            {
                i++;
                continue;
            }
            System.out.println(i);
            i++;
        }
    }
}
