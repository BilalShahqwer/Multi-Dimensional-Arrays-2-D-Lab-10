import java.util.Scanner;
public class Prime_Check_in_Array {
    public static boolean isPrime(int n){
        boolean prime = true ;
        for (int i = 2 ; i < n ; i++){
            if (n%i == 0){
                prime = false ;
                break;
            }
            
        }
        return prime;
    }
    public static Scanner input = new Scanner (System.in);
    public static void main(String[] args) {
        int [][] array = {{11,12,13},{14,15,16},{17,18,19}};
        System.out.println("The 2D array is  ...");
        for (int i = 0 ; i < 3 ; i++){
            for (int j = 0 ; j < 3 ; j++){
                System.out.print(array[i][j]+ "\t");

            }
            System.out.println();
        }
        System.out.println("The prime number in array are ...");
        int n = 0 ;
        for (int i = 0; i < 3; i++) {
            for (int j = 0 ; j< 3 ; j++){
                if (isPrime (array[i][j]) == true){
                    System.out.println(array[i][j]);
                    n++;
                }
               
            }
            
        }
    }
}
