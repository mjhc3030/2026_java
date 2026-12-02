package practice11;

import java.util.Scanner;

public class problem01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int x = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int answer = arr[0];
        int minDiff = Math.abs(arr[0] - x);

        for (int i = 1; i < n; i++) {
            int diff = Math.abs(arr[i] - x);
            if (diff < minDiff) {
                minDiff = diff;
                answer = arr[i];
            }
        }

        System.out.println(answer);

        sc.close();
    }
}