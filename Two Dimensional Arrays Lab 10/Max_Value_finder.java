import java.util.Scanner;
public class Max_Value_finder{
    public static int maxsum(int [] [] matrix ){
        int sum = 0;
        int sum1 = 0;
        int sum2=0;
        int max = 0;
        int row = 0;

        
            for ( int j = 0 ; j < 4 ; j++){
                
                sum += matrix[0][j];
            }
                        for ( int j = 0 ; j < 4 ; j++){
                
                sum1 += matrix[1][j];
            }
                        for ( int j = 0 ; j < 4 ; j++){
                
                sum2 += matrix[2][j];
            }
            if ( sum > sum1 && sum > sum2){
                max = sum;
                row = 1;
               System.out.println("The sum is "+ max);
            }
            else if ( sum1 > sum && sum1 > sum2){
                max = sum1;
                row = 2;
                System.out.println("The sum is "+ max);
             
            }
            else if (sum2 > sum && sum2 > sum){
                max = sum2;
                row = 3;
                //System.out.println("The sum is "+ max);
            
            }
            return row;
            
            
            
        
    }
    public static Scanner input = new Scanner (System.in);
    public static void main(String[] args) {
        int row = 0;
        int [][] matrix = new int [3][4];
        for (int i = 0 ; i< 3 ; i++){
            System.out.println("Enter values for row "+ (i+1));
            for (int j = 0 ; j < 4 ; j++){
                matrix[i][j]= input.nextInt();

            }
        }
        for (int i = 0 ; i< 3 ; i++){

            for (int j = 0 ; j < 4 ; j++){
                System.out.print(matrix[i][j]+ "\t");

            }
            System.out.println();
        }
        System.out.println("The row with highest sum is  " + maxsum(matrix));

    }
}