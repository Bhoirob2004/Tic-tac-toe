import java.util.Scanner;

public class index {
    public static void print(char[][] arr){
        for(int i = 0 ; i < arr.length ; i++){
           for(int j = 0 ; j < arr[0].length; j++){
            System.out.print(arr[i][j] + "");
           } 
           System.out.println(" "); // changed from System.err to System.out
        }
    }

    public static boolean win(char[][] arr){
        // check rows
        for(int i = 0; i < 3; i++){
            if(arr[i][0] != ' ' && arr[i][0] == arr[i][1] && arr[i][1] == arr[i][2]){
                return true;
            }
        }
        // check columns
        for(int j = 0; j < 3; j++){
            if(arr[0][j] != ' ' && arr[0][j] == arr[1][j] && arr[1][j] == arr[2][j]){
                return true;
            }
        }
        // check diagonals
        if(arr[0][0] != ' ' && arr[0][0] == arr[1][1] && arr[1][1] == arr[2][2]){
            return true;
        }
        if(arr[0][2] != ' ' && arr[0][2] == arr[1][1] && arr[1][1] == arr[2][0]){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        char[][] arr = new char[3][3];

        // fill with space so board looks clean
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                arr[i][j] = ' ';
            }
        }

        Scanner x = new Scanner(System.in);

        for(int i = 0 ; i < 9 ; i++){
            if(i % 2 == 0){
                System.out.println("Player X");
                int axis = x.nextInt();
                if(arr[axis/10][axis%10] != ' '){
                    System.out.println("Spot taken! Try again");
                    i--;
                    continue;
                }
                arr[axis/10][axis%10] = 'X';
                System.out.println("The matrix is :- ");
                print(arr);
                if(win(arr)){
                    System.out.println("player 1 wins");
                    break;
                }
            } else {
                System.out.println("Player O");
                int axis = x.nextInt();
                if(arr[axis/10][axis%10] != ' '){
                    System.out.println("Spot taken! Try again");
                    i--;
                    continue;
                }
                arr[axis/10][axis%10] = 'O';
                System.out.println("The matrix is :- ");
                print(arr);
                if(win(arr)){
                    System.out.println("player 2 wins");
                    break;
                }
            }
        }
        System.out.println("Game over!");
    }
}
