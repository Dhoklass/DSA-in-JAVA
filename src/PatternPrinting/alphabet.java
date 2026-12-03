package PatternPrinting;

import java.util.*;
public class alphabet {
    static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter no of rows to print : ");
        int row = sc.nextInt();

        System.out.print("Enter no of columns to print and alphabets upto: ");
        int column = sc.nextInt();

        // typecasting to print the Alphabet A as A = 65 (Ascii value)
//
//        for(int i = 0; i < row; i++){
//            for (int j = 1; j <= column; j++) {
//                System.out.print( (char)(j + 64)  + " ");   // For capital alphabets (A = 65)
//            }

        for(int i = 0; i < row; i++){
            for (int j = 1; j <= column; j++) {
                System.out.print( (char)(j + 96)  + " ");   // For small alphabets (a = 97)
            }
            System.out.println();
        }
    }
}
