import java.util.Scanner;

public class index {
    public static void print(char[][] arr){
        for(int i = 0 ; i < arr.length ; i++){
           for(int j = 0 ; j < arr[0].length; j++){
            System.out.print(arr[i][j] + "");
           } 
           System.err.println(" ");
        }
    }
    public static void main(String[] args) {
        char[][] arr = new char[3][3];
         for(int i = 0 ; i < arr.length ; i++){
           for(int j = 0 ; j < arr[0].length; j++){
            arr[i][j] = '_';

           } 
        }
        for(int i = 0 ; i < 9 ; i++){
            if(i % 2 == 0){
                System.err.println("Player X");
                Scanner x = new Scanner(System.in);
                int axis = x.nextInt();
                arr[axis/10][axis%10] = 'X';
                System.out.println("The matrix is :- ");
                print(arr);

            }else{
                System.err.println("Player O");
                Scanner x = new Scanner(System.in);
                int axis = x.nextInt();
                arr[axis/10][axis%10] = 'O';
                System.out.println("The matrix is :- ");
                print(arr);
            }
        }
    }
}
