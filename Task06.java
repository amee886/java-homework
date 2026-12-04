import java.util.Scanner;

public class Task06 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите x: ");
        double x = scanner.nextDouble();
        System.out.print("Введите n: ");
        int n = scanner.nextInt();
        System.out.print("Введите e: ");
        double e = scanner.nextDouble();

        if (x <= -1 || x>=1 || n<1 || e<= 0){
            System.out.println("Ошибка ввода!");
            scanner.close();
            return;
        }
        double a = 1;
        double sum1 = 0;
        double sum2 = 0;
        double sum3 = 0;

        for (int i = 0; i<n;i++){
            sum1 += a;

            if (Math.abs(a) > e){
                sum2 += a;
            }
            if (Math.abs(a) > e/10){
                sum3 += a;
            }
            a = a * (2.0 * i + 1)/(2 * i + 2) * x * x;

        }

        double result = 1/Math.sqrt(1-x*x);

        System.out.println("Сумма n слагаемых: " + sum1);
        System.out.println("Сумма при e: " + sum2);
        System.out.println("Сумма при e/10: " + sum3);
        System.out.println("Значение функции: " + result);

        scanner.close();





    }
}
