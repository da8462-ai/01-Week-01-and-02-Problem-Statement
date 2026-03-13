import java.util.*;

public class Problem7 {

    HashMap<String, Integer> queryFreq = new HashMap<>();

    public void addQuery(String query) {
        queryFreq.put(query, queryFreq.getOrDefault(query, 0) + 1);
    }

    public List<String> search(String prefix) {

        PriorityQueue<Map.Entry<String,Integer>> pq =
                new PriorityQueue<>((a,b)->b.getValue()-a.getValue());

        for (Map.Entry<String,Integer> e : queryFreq.entrySet()) {
            if (e.getKey().startsWith(prefix)) {
                pq.add(e);
            }
        }

        List<String> result = new ArrayList<>();

        int count = 0;
        while (!pq.isEmpty() && count < 10) {
            result.add(pq.poll().getKey());
            count++;
        }

        return result;
    }

    public static void main(String[] args) {

        Problem7 system = new Problem7();

        system.addQuery("java tutorial");
        system.addQuery("javascript");
        system.addQuery("java download");
        system.addQuery("java tutorial");

        System.out.println(system.search("jav"));
    }
}