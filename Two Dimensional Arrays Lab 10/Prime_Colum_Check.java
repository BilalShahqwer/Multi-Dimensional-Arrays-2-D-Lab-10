import java.util.Scanner;

public class Prime_Colum_Check {

    public static Scanner input = new Scanner(System.in);

    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {

        int[][] matrix = new int[3][4];

        System.out.println("Enter values for a 3x4 matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                matrix[i][j] = input.nextInt();
            }
        }

        int maxRowPrimes = -1;
        int rowIndex = 0;

        for (int i = 0; i < 3; i++) {
            int count = 0;
            for (int j = 0; j < 4; j++) {
                if (isPrime(matrix[i][j])) {
                    count++;
                }
            }
            if (count > maxRowPrimes) {
                maxRowPrimes = count;
                rowIndex = i;
            }
        }

        int maxColPrimes = -1;
        int colIndex = 0;

        for (int j = 0; j < 4; j++) {
            int count = 0;
            for (int i = 0; i < 3; i++) {
                if (isPrime(matrix[i][j])) {
                    count++;
                }
            }
            if (count > maxColPrimes) {
                maxColPrimes = count;
                colIndex = j;
            }
        }

        System.out.println("Row with maximum prime numbers: Row " + rowIndex);
        System.out.println("Column with maximum prime numbers: Column " + colIndex);
    }
}
