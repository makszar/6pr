import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in);
             FileWriter writer = new FileWriter("notes.txt", false)) {
            System.out.print("Введите текст для записи: ");
            writer.write(scanner.nextLine());
            writer.write(System.lineSeparator());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
