package streams;
import java.util.Arrays;
import java.util.List;

public class FilterMapDemo {
    public static void main(String[] args){
        List<Integer>names=Arrays.asList(5,10,15,20);
        names.stream().filter(n->n<=10).map(n->n*1).forEach(n->System.out.println(n));
    }
    
}
