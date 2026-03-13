import java.util.*;

public class Problem10 {

    LinkedHashMap<String,String> L1 =
            new LinkedHashMap<>(10000,0.75f,true);

    HashMap<String,String> L2 = new HashMap<>();

    HashMap<String,String> database = new HashMap<>();

    public String getVideo(String id) {

        if (L1.containsKey(id)) {
            return "L1 HIT";
        }

        if (L2.containsKey(id)) {
            L1.put(id,L2.get(id));
            return "L2 HIT → Promoted to L1";
        }

        if (database.containsKey(id)) {
            L2.put(id,database.get(id));
            return "DB HIT → Added to L2";
        }

        return "Video not found";
    }

    public static void main(String[] args) {

        Problem10 cache = new Problem10();

        cache.database.put("video123","data");
        cache.database.put("video999","data");

        System.out.println(cache.getVideo("video123"));
        System.out.println(cache.getVideo("video123"));
        System.out.println(cache.getVideo("video999"));
    }
}
