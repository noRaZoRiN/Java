import java.io.IOException;
import java.util.Scanner;


public class BEEC1016{
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        int distance = scanner.nextInt();
        int minutes = distance * 2;
        System.out.printf("%d minutos%n", minutes);
        scanner.close();
    }
}