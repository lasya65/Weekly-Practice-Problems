
import java.util.*;

public class Problem7_AutocompleteSystem {

    private Map<String, Integer> frequency = new HashMap<>();

    public void addWord(String word) {
        frequency.put(word, frequency.getOrDefault(word, 0) + 1);
    }

    public List<String> autocomplete(String prefix) {
        List<String> results = new ArrayList<>();
        for (String word : frequency.keySet()) {
            if (word.startsWith(prefix)) {
                results.add(word);
            }
        }
        results.sort((a,b)->frequency.get(b)-frequency.get(a));
        return results;
    }
}
