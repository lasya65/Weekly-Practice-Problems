
import java.util.*;

public class Problem5_RealTimeAnalytics {
    private Map<String, Integer> pageViews = new HashMap<>();

    public void recordVisit(String page) {
        pageViews.put(page, pageViews.getOrDefault(page, 0) + 1);
    }

    public int getViews(String page) {
        return pageViews.getOrDefault(page, 0);
    }

    public String mostVisited() {
        return Collections.max(pageViews.entrySet(), Map.Entry.comparingByValue()).getKey();
    }
}
