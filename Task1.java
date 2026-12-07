import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Task1 {

    public static String firstLongestString(String filename) throws IOException {
        if (filename == null) {
            throw new NullPointerException("Ім'я файлу не може бути null");
        }
        if (filename.trim().isEmpty()) {
            throw new IllegalArgumentException("Ім'я файлу не може бути порожнім");
        }

        String longest = null;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String currentLine;
            while ((currentLine = reader.readLine()) != null) {
                // Строга нерівність (>), щоб зберегти саме ПЕРШИЙ найдовший рядок
                if (longest == null || currentLine.length() > longest.length()) {
                    longest = currentLine;
                }
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        String testFileName = "test_task1.txt";

        // Тестування роботи методу
        try {
            String result = firstLongestString(testFileName);
            System.out.println("Найдовший рядок у файлі: \"" + result + "\"");
        } catch (IOException e) {
            System.err.println("Помилка при роботі з файлом: " + e.getMessage());
        }

        // Перевірка валідації вхідних даних (ОДЗ)
        try {
            firstLongestString(null);
        } catch (Exception e) {
            System.out.println("Перехоплено очікуване виключення: " + e.getClass().getSimpleName() + " — " + e.getMessage());
        }
    }
}