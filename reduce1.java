import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.stream.Stream;
import java.util.stream.Stream;
class aim implements BinaryOperator<Integer>{

    @Override
    public Integer apply(Integer i, Integer j) {
        return i+j;
    }
}

public class reduce1 {
    public static void main(String[] args){
        List<Integer> l= Arrays.asList(1,2,3,5,6,4,9);
//        Stream<Integer> s=l.stream();
//        Stream<Integer> s1=s.filter(i->i%2==0);
//        Stream<Integer> s2=s1.map(i->i*2);
//        BinaryOperator<Integer> b=new aim();
//        int r =s2.reduce(0,b);
//        System.out.println(r);
//        s2.forEach(System.out::println);

       //int r=l.stream() .filter(i->i%2==0).map(i->i*2).reduce(0,(Integer i,Integer j)
        //System.out.println(r);

    }
}
