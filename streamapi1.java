import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;

public class streamapi1 {
    public static void main (String[] args){
        List<Integer> l=Arrays.asList(1,2,3,5,6,4,9);
        Stream<Integer> s=l.stream();
        //System.out.println(l);
        s.forEach(System.out::println);

    }
}
/* filter>>>
map   >> key and value pair>>> function
reduce >> combine the data
all three available in stream
 */
