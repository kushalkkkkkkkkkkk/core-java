package collections;
import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args){
        Map<String,Integer> marks=new HashMap<>();
        marks.put("java",40 );
        marks.put("python",50);
        marks.put("math",90);
        System.out.println(marks.get("java"));
    }
    
}
