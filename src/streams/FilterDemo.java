package streams;
import java.util.Arrays;
import java.util.List;

public class FilterDemo {
    public static void main(String[] args){
        List<Integer>number=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        number.stream().filter(n -> n >= 6).forEach(n->System.out.println(n));
    }
    
}
