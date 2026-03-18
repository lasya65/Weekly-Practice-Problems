
import java.util.*;

public class Problem6_DistributedRateLimiter {

    private Map<String, Queue<Long>> requests = new HashMap<>();
    private int limit = 5;
    private long window = 1000;

    public boolean allowRequest(String user) {
        long now = System.currentTimeMillis();
        requests.putIfAbsent(user, new LinkedList<>());

        Queue<Long> q = requests.get(user);
        while (!q.isEmpty() && now - q.peek() > window) {
            q.poll();
        }

        if (q.size() < limit) {
            q.add(now);
            return true;
        }

        return false;
    }
}
