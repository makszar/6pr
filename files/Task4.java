import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in);
             FileWriter writer = new FileWriter("notes.txt", true)) {
            System.out.print("Введите текст для добавления: ");
            writer.write(scanner.nextLine());
            writer.write(System.lineSeparator());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
