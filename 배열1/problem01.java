package practice08;

import java.util.Scanner;

public class problem01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] arr = new double[10];

        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextDouble();
        }

        for (int i = 9; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}