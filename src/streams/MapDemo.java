package streams;
import java.util.Arrays;
import java.util.List;

public class MapDemo {
    public static void main(String[] args){
        List<Integer>names=Arrays.asList(1,2,3,4,5,6,78,9);
        names.stream().map(n->n*2).forEach(n->System.out.println(n));
    }
    
}
