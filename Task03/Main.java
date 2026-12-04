import java.util.Scanner;


public class Main{
    public static final Line L1 = new Line(-1,6,5.0/2);

    public static final HorizontalParabola P1 = new HorizontalParabola(2,2,1);

    public static SimpleColor getColor(double x, double y){
        if (P1.isPointRightOfParabola(x, y)){
            return SimpleColor.ORANGE;

        }
        if (y < -2 && L1.isPointAboveLine(x, y)){
            return SimpleColor.GREEN;

        }
        if (y < -2 && !L1.isPointAboveLine(x, y)){
            return SimpleColor.GRAY;
        }

        return SimpleColor.GRAY;


    }
    public static void printColorForPoint(double x, double y){
        SimpleColor color = getColor(x, y);

        System.out.println("(" + x + ", " + y + ") -> " + color);
    }

    public static void main(String[] args) {
        printColorForPoint(1, 1);          // GRAY
        printColorForPoint(5, 3);          // ORANGE
        printColorForPoint(-6, -6.123);    // GREEN
        printColorForPoint(-5, -4.5);      // YELLOW
        printColorForPoint(3, -3);         // YELLOW


        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите x: ");
        double x =scanner.nextDouble();

        System.out.println("Введите y: ");
        double y =scanner.nextDouble();

        printColorForPoint(x, y);

        scanner.close();
    }
}

