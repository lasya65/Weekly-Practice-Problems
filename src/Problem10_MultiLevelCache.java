
import java.util.*;

public class Problem10_MultiLevelCache {

    private Map<Integer,String> L1 = new HashMap<>();
    private Map<Integer,String> L2 = new HashMap<>();

    public void put(int key,String value){
        L1.put(key,value);
        L2.put(key,value);
    }

    public String get(int key){
        if(L1.containsKey(key)) return L1.get(key);

        if(L2.containsKey(key)){
            String val = L2.get(key);
            L1.put(key,val);
            return val;
        }

        return null;
    }
}
