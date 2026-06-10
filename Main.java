import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите высоту (m): ");
        int m = scanner.nextInt();

        System.out.print("Введите ширину (n): ");
        int n = scanner.nextInt();

        int[][] matrix = new int[m][n];

        // Заполнение колец
        int num = 1;
        int top = 0, bottom = m - 1, left = 0, right = n - 1;

        while (top <= bottom && left <= right) {
            // Верхняя строка
            for (int i = left; i <= right; i++) matrix[top][i] = num;
            // Правый столбец
            for (int i = top + 1; i <= bottom; i++) matrix[i][right] = num;
            // Нижняя строка
            if (top != bottom)
                for (int i = right - 1; i >= left; i--) matrix[bottom][i] = num;
            // Левый столбец
            if (left != right)
                for (int i = bottom - 1; i > top; i--) matrix[i][left] = num;

            top++; bottom--; left++; right--;
            num++;
        }

        // Вывод на экран
        System.out.println("\nМатрица:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }

        // Сохранение в файл
        try {
            FileWriter writer = new FileWriter("result.txt");
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    writer.write(matrix[i][j] + "\t");
                }
                writer.write("\n");
            }
            writer.close();
            System.out.println("\nРезультат сохранён в файл result.txt");
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
        }

        scanner.close();
    }
}