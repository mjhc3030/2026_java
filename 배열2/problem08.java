package practice09;

import java.util.Scanner;

public class problem08 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[4][2];
        int total = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 2; j++) {
                arr[i][j] = sc.nextInt();
                total += arr[i][j];
            }
        }

        for (int i = 0; i < 4; i++) {
            int sum = 0;
            for (int j = 0; j < 2; j++) {
                sum += arr[i][j];
            }
            System.out.print(sum / 2 + " ");
        }
        System.out.println();

        for (int j = 0; j < 2; j++) {
            int sum = 0;
            for (int i = 0; i < 4; i++) {
                sum += arr[i][j];
            }
            System.out.print(sum / 4 + " ");
        }
        System.out.println();

        System.out.println(total / 8);

        sc.close();
    }
}