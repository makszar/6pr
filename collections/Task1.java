import java.util.ArrayList;

public class Task1 {
    public static void main(String[] args) {
        ArrayList<String> states = new ArrayList<>();
        states.add("Германия");
        states.add("Франция");
        states.add("Великобритания");
        states.add("Испания");
        states.add(1, "Италия");
        System.out.println(states.get(1));
        states.set(1, "Дания");
        System.out.println("Количество: " + states.size());
        for (String state : states) {
            System.out.println(state);
        }
        System.out.println("Содержит Германию: " + states.contains("Германия"));
        states.remove("Германия");
        states.remove(0);
        Object[] countries = states.toArray();
        for (Object country : countries) {
            System.out.println(country);
        }
    }
}
