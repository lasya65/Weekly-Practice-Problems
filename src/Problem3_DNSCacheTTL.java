
import java.util.*;

class DNSRecord {
    String ip;
    long expiry;

    DNSRecord(String ip, long ttl) {
        this.ip = ip;
        this.expiry = System.currentTimeMillis() + ttl;
    }
}

public class Problem3_DNSCacheTTL {
    private Map<String, DNSRecord> cache = new HashMap<>();

    public void put(String domain, String ip, long ttl) {
        cache.put(domain, new DNSRecord(ip, ttl));
    }

    public String get(String domain) {
        DNSRecord rec = cache.get(domain);
        if (rec == null) return null;
        if (System.currentTimeMillis() > rec.expiry) {
            cache.remove(domain);
            return null;
        }
        return rec.ip;
    }
}
