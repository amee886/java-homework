
import java.util.Scanner;

public class Task07 {

    public static int solution(int[] a) {
        int min = a[0];
        int pos = 0;

        for (int i = 1; i < a.length; i++) {
            if (a[i] <= min) {
                min = a[i];
                pos = i;
            }
        }

        return pos;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите числа через пробел:");
        String[] input = scanner.nextLine().trim().split("\\s+");

        int[] a = new int[input.length];

        for (int i = 0; i < input.length; i++) {
            a[i] = Integer.parseInt(input[i]);
        }

        if (a.length > 0) {
            System.out.println("Индекс: " + solution(a));
        }

        scanner.close();
    }
}
