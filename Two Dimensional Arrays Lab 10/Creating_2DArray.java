import java.util.Scanner;
public class Creating_2DArray{
    public static void main(String[] args) {
        
    
    Scanner input = new Scanner(System.in);
    int [][] array = new int [3][4];

    for (int i = 0 ; i < 3 ; i++){
        System.out.println("Enter array of element of row # "+ (i+1));
        for (int j = 0; j < 4 ; j++){
            array[i][j]= input.nextInt();
        }
    

            
        
    }
    System.out.println("The given 2D array is ....");
    for (int i = 0; i < array.length; i++) {
        for (int j = 0 ; j < 4 ; j++){
            System.out.println(array[i][j]+ "\t");

        }
        System.out.println();

        
    }
    int sum ;
    for (int i = 0 ; i < 3 ; i++){
        sum = 0 ;
        for (int j = 0 ; j < 4 ; j++){
            sum += array [i][j];
        }
        System.out.println("The sum of the row "+ (i + 1) + "is "+ sum);
    }
    
        
}
}