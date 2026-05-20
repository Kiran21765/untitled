import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class filter1 {
    public static void main (String [] args) {
        List<Integer> l = Arrays.asList(1, 2, 3, 5, 6, 4, 9);
        Stream<Integer> s = l.stream();
        s.filter(i -> i % 2 == 0)
                .forEach(System.out::println);
        /// wrong
//        Predicate<Integer> a = new Predicate<Integer>() {
//            @Override
//            public boolean test(Integer i) {
//                return i%2==0;
//                s.filter(s)
//              .forEach(System.out::println);
//
//            }
//        };

    }
}
