import java.util.Scanner;


public class Task11{
    public static String encode(String text){
        String[] alphabets = {
            "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ", 
            "абвгдеёжзийклмнопрстуфхцчшщъыьэюя",
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ",
            "abcdefghijklmnopqrstuvwxyz"
        };
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++){
            char letter = text.charAt(i);
            for (int j = 0; j < alphabets.length; j++){
                String alphabet = alphabets[j];

                int pos = alphabet.indexOf(letter);

                if (pos>=0){
                    int newPos = alphabet.length()-1-pos;

                    letter = alphabet.charAt(newPos);

                    break;
                }
            }

            result.append(letter);
        }
        return result.toString();
    }
    public static String decode(String text){
        return encode(text);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите текст: ");

        String text = scanner.nextLine();

        String encoded = encode(text);

        System.out.println("После кодирования: " + encoded);

        System.out.println("После декодирования: " + decode(encoded));

        scanner.close();
    }
}