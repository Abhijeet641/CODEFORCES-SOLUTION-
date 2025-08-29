import java.util.Scanner;

public class BeautifulMatrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int currentRow = 0, currentCol = 0;

        // Read the 5x5 matrix and find the position of '1'
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                int value = scanner.nextInt();
                if (value == 1) {
                    currentRow = i;
                    currentCol = j;
                }
            }
        }

        // Calculate the Manhattan distance to center (3,3)
        int moves = Math.abs(currentRow - 3) + Math.abs(currentCol - 3);

        // Output the minimum moves
        System.out.println(moves);
        scanner.close();
    }
}
