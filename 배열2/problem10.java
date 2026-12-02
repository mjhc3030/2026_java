package practice09;

import java.util.Scanner;

public class problem10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] arr = new char[3][5];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                arr[i][j] = sc.next().charAt(0);
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                arr[i][j] = (char) (arr[i][j] + 32);
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}