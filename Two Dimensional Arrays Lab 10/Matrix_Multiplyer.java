import java.util.Scanner;

public class Matrix_Multiplyer {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] A = new int[3][4];
        int[][] B = new int[4][3];
        int[][] result = new int[3][3];

        System.out.println("Enter values for the 3x4 matrix:");
        for (int i = 0; i < 3; i++) {
            System.out.println("Enter values for the row :"+ (i+1));
            for (int j = 0; j < 4; j++) {
                A[i][j] = input.nextInt();
            }
        }

        System.out.println("Enter values for the 4x3 matrix:");
        for (int i = 0; i < 4; i++) {
            System.out.println("Enter values for the row :"+ (i+1));
            for (int j = 0; j < 3; j++) {
                B[i][j] = input.nextInt();
            }
        }

       
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[i][j] = 0;
                for (int k = 0; k < 4; k++) {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        System.out.println("\nResultant 3x3 Matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(result[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
