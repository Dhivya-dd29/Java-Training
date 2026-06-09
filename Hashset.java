import java.util.*;

public class Hashset {
    public static void main(String[] args) {
          Map<String, Integer> map = new HashMap<>();
          map.put("Apple", 10);
          map.put("Banana", 5);
          map.put("mango", 1000);
          System.out.println(map.getOrDefault("maaango", 1)); 
          // System.out.println(map.remove("Banana"));
          // update
          // map.put("Apple", 25);
          System.out.println(map);
          // System.out.println(map.containsKey("Apple")); 
          // System.out.println(map.size()); 
          // map.clear();
          // System.out.println(map);
          // System.out.println(map.keySet());
          // System.out.println(map.values());
          for(String s:map.keySet()){
            System.out.println(s+" "+map.get(s));
          }
  }
}