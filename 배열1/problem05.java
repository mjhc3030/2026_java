package practice08;

import java.util.Scanner;

public class problem05 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] arr = new double[6];
        double sum = 0;

        for (int i = 0; i < 6; i++) {
            arr[i] = sc.nextDouble();
            sum += arr[i];
        }

        double avg = sum / 6;

        System.out.printf("%.1f", avg);

        sc.close();
    }
}