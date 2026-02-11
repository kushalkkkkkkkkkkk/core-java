package streams;

import java.util.Arrays;
import java.util.List;

public class FindFirstDemo {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Ram","RaHUL" ,"Shyam", "Kushal");

        names.stream().filter(n->n.startsWith("Ra"))
             .forEach(System.out::println);
    }
}
