import java.util.Scanner;

public class BEEC1020 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.printf("%d ano(s)%n", n/365);
        n %= 365;
        System.out.printf("%d mes(es)%n",n/30);
        System.out.printf("%d dia(s)%n", n%30);
    }
}

