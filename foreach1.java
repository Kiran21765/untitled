import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class foreach1 {
    public static void main(String[] args){
        List<Integer> l= Arrays.asList(1,2,3,5,6,7,9);
        //System.out.println(l);
//        for (int i=0;i<=5;i++){
//            System.out.println(i);
        //}
//        for (int i:l){
//            System.out.println(i);
//        }
        l.forEach(i-> System.out.println(i));
    }
}


// difference between normal interface and functional interface ?