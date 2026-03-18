
import java.util.*;

public class Problem4_PlagiarismDetection {

    public Set<String> getWordSet(String text) {
        String[] words = text.toLowerCase().split("\\W+");
        return new HashSet<>(Arrays.asList(words));
    }

    public double similarity(String a, String b) {
        Set<String> s1 = getWordSet(a);
        Set<String> s2 = getWordSet(b);

        Set<String> intersection = new HashSet<>(s1);
        intersection.retainAll(s2);

        Set<String> union = new HashSet<>(s1);
        union.addAll(s2);

        return (double) intersection.size() / union.size();
    }
}
