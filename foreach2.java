import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
//import java.util.function.Consumer;
//class demo12 implements Consumer<Integer>{
//    @Override
//    public void accept(Integer i) {
//        System.out.println(i);
//
//    }
//}

public class foreach2 {
    public static void main(String[] args) {
        List<Integer> l=Arrays.asList(1,3,5,38,9,6);
//        Consumer<Integer> obj =new demo12();
//        l.forEach(obj);
//        l.forEach(i-> System.out.println(i) );
        System.out.println(l);

    }
}
