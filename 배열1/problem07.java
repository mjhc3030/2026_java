package practice08;

import java.util.Scanner;

public class problem07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[100];
        int count = 0;

        while (count < 100) {
            int n = sc.nextInt();
            if (n == 999) {
                break;
            }
            arr[count++] = n;
        }

        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < count; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("max : " + max);
        System.out.println("min : " + min);

        sc.close();
    }
}