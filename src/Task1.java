import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Task1 {

    public static List<String> getFilms() {
        List<String> films = new ArrayList<>();
        films.add("Титаник — 1997");
        films.add("Матрица — 1999");
        films.add("Начало — 2010");
        films.add("Интерстеллар — 2014");
        films.add("Форрест Гамп — 1994");
        films.add("Побег из Шоушенка — 1994");
        films.add("Зелёная миля — 1999");
        films.add("Аватар — 2009");
        films.add("Тёмный рыцарь — 2008");
        films.add("Джокер — 2019");
        films.add("Бойцовский клуб — 1999");
        films.add("Остров проклятых — 2010");
        films.add("Леон — 1994");
        films.add("Гладиатор — 2000");
        films.add("Дюна — 2021");
        return films;
    }

    public static Map<String, Integer> buildMap(List<String> films) {
        Map<String, Integer> map = new LinkedHashMap<>();   // сохраняет порядок добавления
        for (String film : films) {
            String[] parts = film.split(" — ");
            String title = parts[0].trim();
            int year = Integer.parseInt(parts[1].trim());
            map.put(title, year);
        }
        return map;
    }

    public static void main(String[] args) {
        List<String> films = getFilms();
        System.out.println("Список фильмов (" + films.size() + "):");
        for (String film : films) {
            System.out.println("  " + film);
        }

        Map<String, Integer> map = buildMap(films);
        System.out.println("\nMap (название -> год): " + map);

        System.out.println("\nФильмы, вышедшие до 2010 года:");
        int count = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() < 2010) {
                System.out.println("  " + entry.getKey() + " — " + entry.getValue());
                count++;
            }
        }
        System.out.println("Всего: " + count);
    }
}