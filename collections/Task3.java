import java.util.Arrays;

public class Task3 {
    public static void main(String[] args) {
        MyArrayList<String> states = new MyArrayList<>();
        states.add("Германия");
        states.add("Франция");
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
        System.out.println(Arrays.toString(states.toArray()));

        MyArrayList<Integer> numbers = new MyArrayList<>();
        for (int i = 0; i < 15; i++) {
            numbers.add(i);
        }
        System.out.println(numbers);
    }
}
