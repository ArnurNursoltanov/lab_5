import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Task2 {
    public static void main(String[] args) {
        Map<String, Integer> map = Task1.buildMap(Task1.getFilms());

        List<Map.Entry<String, Integer>> list = new ArrayList<>(map.entrySet());

        Collections.sort(list, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> a, Map.Entry<String, Integer> b) {
                int byYear = Integer.compare(a.getValue(), b.getValue());
                if (byYear != 0) {
                    return byYear;
                }
                return a.getKey().compareTo(b.getKey());
            }
        });

        System.out.println("Фильмы, отсортированные по году выхода:");
        int i = 1;
        for (Map.Entry<String, Integer> entry : list) {
            System.out.println(i + ". " + entry.getKey() + " — " + entry.getValue());
            i++;
        }
    }
}