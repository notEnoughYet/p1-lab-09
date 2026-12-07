import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class Task7 {

    public static byte checkSum(String filename) throws IOException {
        if (filename == null) {
            throw new NullPointerException("Ім'я файлу не може бути null");
        }
        if (filename.trim().isEmpty()) {
            throw new IllegalArgumentException("Ім'я файлу не може бути порожнім");
        }

        byte checksum = 0;
        byte[] buffer = new byte[4096]; // Буфер на 4 КБ для швидкого блокового читання

        try (InputStream is = new FileInputStream(filename)) {
            int bytesRead;
            while ((bytesRead = is.read(buffer)) != -1) {
                // Ітеруємось лише по фактично прочитаних байтах у буфері
                for (int i = 0; i < bytesRead; i++) {
                    checksum ^= buffer[i];
                }
            }
        }

        return checksum;
    }

    public static void main(String[] args) {
        String testBinFile = "test_task7.bin";

        // Тестування роботи методу
        try {
            byte sum = checkSum(testBinFile);
            System.out.printf("Контрольна сума файлу (XOR): %d (0x%02X)%n", sum, sum);
        } catch (IOException e) {
            System.err.println("Помилка при роботі з бінарним файлом: " + e.getMessage());
        }

        // Перевірка валідації вхідних даних (ОДЗ)
        try {
            checkSum("");
        } catch (Exception e) {
            System.out.println("Перехоплено очікуване виключення: " + e.getClass().getSimpleName() + " — " + e.getMessage());
        }
    }
}
