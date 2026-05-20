import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.stream.Stream;
public class streamapi2 {
    public static void main (String[] args){
        List<String> names= Arrays.asList("anu","rose","ram","ankitha","roman");
//        Stream<String> s1=names.stream();
//        Stream<String> s2=s1.filter(name -> name.startsWith("r"));
//        Stream<String> s3=s2.map(name -> name.toUpperCase());
//        s3.forEach(System.out::println);
        Stream<String> s1=names.stream().filter(name -> name.startsWith("r")).map(name -> name.toUpperCase());
        s1.forEach(System.out::println);




    }
}
