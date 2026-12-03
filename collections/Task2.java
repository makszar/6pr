import java.util.LinkedList;

public class Task2 {
    public static void main(String[] args) {
        LinkedList<String> states = new LinkedList<>();
        states.add("Германия");
        states.add("Франция");
        states.addLast("Великобритания");
        states.addFirst("Испания");
        states.add(1, "Италия");
        System.out.println("Количество: " + states.size());
        System.out.println(states.get(1));
        states.set(1, "Дания");
        for (String state : states) {
            System.out.println(state);
        }
        System.out.println("Содержит Германию: " + states.contains("Германия"));
        states.remove("Германия");
        states.removeFirst();
        states.removeLast();
        System.out.println(states);

        LinkedList<Person> people = new LinkedList<>();
        people.add(new Person("Mike"));
        people.addFirst(new Person("Tom"));
        people.addLast(new Person("Nick"));
        people.remove(1);
        for (Person person : people) {
            System.out.println(person.getName());
        }
        System.out.println(people.getFirst().getName());
    }
}

class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
