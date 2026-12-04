import java.util.Scanner;

public class HeartPattern {
    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter heart size: ");
        int n = sc.nextInt();
    String red ="\u001B[31m";
    String reset ="\u001B[0m";

        // Upper Part
        for (int i = n / 2; i <= n; i += 2) {

            for (int j = 1; j < n - i; j += 2) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
                Thread.sleep(200);
            }

            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
                Thread.sleep(200);
            }

            System.out.println();
        }

        // Lower Part
        for (int i = n; i >= 1; i--) {

            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= (i * 2) - 1; j++) {
                System.out.print("*");
                Thread.sleep(200);
            }

            System.out.println();
        }

        sc.close();
    }

    
}
