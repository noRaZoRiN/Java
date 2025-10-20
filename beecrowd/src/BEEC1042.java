import java.io.IOException;
import java.util.Scanner;
    /**
     * IMPORTANT:
     *      O nome da classe deve ser "Main" para que a sua solução execute
     *      Class name must be "Main" for your solution to execute
     *      El nombre de la clase debe ser "Main" para que su solución ejecutar
     */
    public class BEEC1042 {
        public static void main(String[] args) throws IOException {
            Scanner scanner = new Scanner(System.in);

            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();

            int originalA = a;
            int originalB = b;
            int originalC = c;

            if (a > b) {
                int temp = a;
                a = b;
                b = temp;
            }
            if (a > c) {
                int temp = a;
                a = c;
                c = temp;
            }
            if (b > c) {
                int temp = b;
                b = c;
                c = temp;
            }

            System.out.println(a);
            System.out.println(b);
            System.out.println(c);

            System.out.println();

            System.out.println(originalA);
            System.out.println(originalB);
            System.out.println(originalC);

            scanner.close();
        }
}

