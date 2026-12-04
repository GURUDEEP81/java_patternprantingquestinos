import java.util.Scanner;

public class co{

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter heart size: ");
        int n = sc.nextInt();
        // terminal ka width 
        int terminalWidth=100;

        // Rainbow colors
        String[] colors = {
            "\u001B[31m", // Red
            "\u001B[33m", // Yellow
            "\u001B[32m", // Green
            "\u001B[36m", // Cyan
            "\u001B[34m", // Blue
            "\u001B[35m"  // Purple
        };

        String reset = "\u001B[0m";
        int count = 0;

        System.out.println("\nCreating Rainbow Heart ❤️\n");

        // Upper Part
        for (int i = n / 2; i <= n; i += 2) {
            int totalWidth=(2*i)+(n-i);
            int leftSpace=(terminalWidth-totalWidth)/2;

            for (int j = 1; j < n - i; j += 2) {
                System.out.print(" ");
            }

            // Left stars
            for (int j = 1; j <= i; j++) {

                System.out.print(colors[count % colors.length]
                        + "*" + reset);

                count++;
                Thread.sleep(150);
            }

            // Middle spaces
            for (int j = 1; j <= i; j++) {
                System.out.print(" ");
            }

            // Right stars
            for (int j = 1; j <= n-i; j++) {

                System.out.print(colors[count % colors.length]
                        + "*" + reset);

                count++;
                Thread.sleep(150);
            }

            System.out.println();
        }

        // Lower Part
        for (int i = n; i >= 1; i--) {
             int totalWidth=(2*i)-1;
            int leftSpace=(terminalWidth-totalWidth)/2;


            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= (i * 2) - 1; j++) {

                System.out.print(colors[count % colors.length]
                        + "*" + reset);

                count++;
                Thread.sleep(150);
            }

            System.out.println();
        }

        System.out.println("\n❤️ Rainbow Heart Completed! ❤️");

        sc.close();
    }
}