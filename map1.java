import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;
//class demo3 implements FunctionalInterface{
//
//    @Override
//    public Class<? extends Annotation> annotationType() {
//        return i*2;
    //}
//}
public class map1 {
    public static void main(String[] args){
        List<Integer> l=Arrays.asList(1,2,3,5,6,4,9);
        Stream<Integer> s=l.stream();
        Stream<Integer> s1=s.filter(i->i%2==0);
        Stream<Integer> s2=s1.map(i->i*2);
        s2.forEach(System.out::println);
    }
}

/*
class demo imp binart oper int
pub int apply (integer i integer j
return i+j;


binary operator b=new demo();
int r=s2.reduce(0,b)
s.o.p (r)
 */
