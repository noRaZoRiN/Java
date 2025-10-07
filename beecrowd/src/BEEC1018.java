import java.util.Scanner;

public class BEEC1018 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        System.out.println(N);

        int[] notes = {100, 50, 20, 10, 5, 2, 1};

        for (int note : notes) {
            int count = N / note;
            System.out.printf("%d nota(s) de R$ %d,00%n", count, note);
            N = N % note; // remainder for next step
        }

        scanner.close();
    }
}
