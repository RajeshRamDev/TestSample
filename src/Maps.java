import java.util.*;

public class Maps {
    //Map<Integer,String> nameMap = new HashMap<>();
    //Map<Integer,String> nameMap = new LinkedHashMap<>();
    //Map<Integer,String> nameMap = new TreeMap<>();
    Map<Integer,String> nameMap = new Hashtable<>();
    public void mapMethod()
    {
        nameMap.put(100,"Raj");
        nameMap.put(200,"Ram");
        nameMap.put(300,"Dev");
        nameMap.put(400,"John");
        nameMap.put(500,"Jack");
        for(Map.Entry<Integer,String>m:nameMap.entrySet())
        {
            int key = m.getKey();
            String value = m.getValue();
            System.out.println("Key: "+key);
            System.out.println("Value: "+value);
        }
    }

    public static void main(String[] args) {
        Maps mp = new Maps();
        mp.mapMethod();
    }
}
