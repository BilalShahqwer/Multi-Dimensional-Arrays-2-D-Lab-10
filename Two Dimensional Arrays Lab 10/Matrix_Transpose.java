import java.util.Scanner;

public class Matrix_Transpose {
    public static int[][] transpose (int [][]matrix ){
        int [] [] tran = new int [4][3];
        for ( int i = 0 ; i< 4;i++){
            for (int j = 0 ; j< 3;j++){
                tran[i][j]= matrix [j][i];

            }
        }
        return tran;
    }
    public static Scanner Input = new Scanner ( System.in);
    public static void main(String[] args) {
        int matrix [] [] = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        int matrix2 [][]=new int [4][3];
        System.out.println("The Orignal matrix is ....");
        for (int i =0 ; i < 3 ; i++){
            for ( int j = 0 ; j < 4 ; j++){
                System.out.print(matrix[i][j]+"\t");
            }
            System.out.println();
        }
        matrix2 = transpose(matrix);
        System.out.println("Transpose of given matrix is ....");
        for ( int i = 0 ; i < 4 ; i++){
            for (int j =0 ; j< 3; j++){
                System.out.print(matrix2[i][j]+ "\t");
            }
            System.out.println();
        }
    }    
}
