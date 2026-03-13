import java.util.*;

class TokenBucket {
    int tokens;
    int maxTokens;
    long lastRefill;

    TokenBucket(int maxTokens) {
        this.maxTokens = maxTokens;
        this.tokens = maxTokens;
        this.lastRefill = System.currentTimeMillis();
    }

    void refill() {
        long now = System.currentTimeMillis();
        long diff = now - lastRefill;

        if (diff >= 3600000) { // 1 hour
            tokens = maxTokens;
            lastRefill = now;
        }
    }
}

public class Problem6 {

    private HashMap<String, TokenBucket> clients = new HashMap<>();
    private int LIMIT = 1000;

    public synchronized String checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId, new TokenBucket(LIMIT));
        TokenBucket bucket = clients.get(clientId);

        bucket.refill();

        if (bucket.tokens > 0) {
            bucket.tokens--;
            return "Allowed (" + bucket.tokens + " requests remaining)";
        } else {
            return "Denied (limit exceeded)";
        }
    }

    public static void main(String[] args) {

        Problem6 limiter = new Problem6();

        System.out.println(limiter.checkRateLimit("abc123"));
        System.out.println(limiter.checkRateLimit("abc123"));
        System.out.println(limiter.checkRateLimit("abc123"));
    }
}
