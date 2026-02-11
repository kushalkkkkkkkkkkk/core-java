package streams;
import java.util.Arrays;
import java.util.List;

public class Sorteddemo {
    public static void main(String[] args){
        List<Integer>names=Arrays.asList(8,7,6,9,0);
        names.set(0,100);
        names.stream().sorted().forEach(System.out::println);
    }
    
}
