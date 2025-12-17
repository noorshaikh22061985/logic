import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test {

    private static Map<Integer, Integer> packed;

    public static void main(String[] args) {
        System.out.println("Hi");

        System.out.println("REPLACE FUNCTION Begin");
        String data = "I am travelling from source till destination.";
        System.out.println("culprit = " + data);
        System.out.println("Heart = " + data);
        String output = data.replace("destination.","Mirzapur");
        System.out.println("culprit = " + output);
        System.out.println("REPLACE FUNCTION End");
        List<String> ll = new ArrayList<String>();

        ll.add("test");

        for(String str : ll) {
            System.out.println("Hi" + str);
        }


       // Map<Integer,Integer> packed = new HashMap<Integer, Integer>();
        //packed.put(0, 3);
        //packed.put(0, 28);

        Map<? extends Serializable, Integer> packed = Map.of(0, 3, "0", 28);

        System.out.println(packed);

        //iterate map
        for (Map.Entry<? extends Serializable, Integer> entry : packed.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }


    }
}
