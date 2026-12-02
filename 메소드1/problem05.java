package practice10;

import java.util.Scanner;

public class problem05 {

    static int[][] arr = new int[4][4];

    static void input(Scanner sc) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
    }

    static void calc() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][3] += arr[i][j];
                arr[3][j] += arr[i][j];
                arr[3][3] += arr[i][j];
            }
        }
    }

    static void output() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        input(sc);
        calc();
        output();

        sc.close();
    }
}