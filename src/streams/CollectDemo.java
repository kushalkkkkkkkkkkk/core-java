package streams;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectDemo {
    public static void main(String[] args){
        List<Integer>numbers=Arrays.asList(10,20,30,40);
        List<String>result=numbers.stream().filter(n->n>10).map(num->num.toString()).collect(Collectors.toList());
        System.out.println(result);
    }
}
