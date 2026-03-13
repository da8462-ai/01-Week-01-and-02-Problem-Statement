import java.util.*;

class DNSEntry {
    String domain;
    String ip;
    long expiryTime;

    DNSEntry(String domain, String ip, int ttl) {
        this.domain = domain;
        this.ip = ip;
        this.expiryTime = System.currentTimeMillis() + ttl * 1000;
    }

    boolean isExpired() {
        return System.currentTimeMillis() > expiryTime;
    }
}

public class Problem3 {

    private HashMap<String, DNSEntry> cache = new HashMap<>();
    private int hits = 0;
    private int misses = 0;

    public String resolve(String domain) {

        if (cache.containsKey(domain)) {
            DNSEntry entry = cache.get(domain);

            if (!entry.isExpired()) {
                hits++;
                return "Cache HIT → " + entry.ip;
            } else {
                cache.remove(domain);
                System.out.println("Cache EXPIRED");
            }
        }

        misses++;
        String newIP = queryUpstream(domain);
        cache.put(domain, new DNSEntry(domain, newIP, 5));

        return "Cache MISS → Query upstream → " + newIP;
    }

    private String queryUpstream(String domain) {
        return "172.217." + new Random().nextInt(200) + "." + new Random().nextInt(200);
    }

    public void getCacheStats() {
        int total = hits + misses;
        double hitRate = total == 0 ? 0 : (hits * 100.0 / total);
        System.out.println("Hit Rate: " + hitRate + "%");
    }

    public static void main(String[] args) throws Exception {

        Problem3 dns = new Problem3();

        System.out.println(dns.resolve("google.com"));
        System.out.println(dns.resolve("google.com"));

        Thread.sleep(6000);

        System.out.println(dns.resolve("google.com"));

        dns.getCacheStats();
    }
}