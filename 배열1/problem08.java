package practice08;

import java.util.Scanner;

public class problem08 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[100];
        int count = 0;

        while (count < 100) {
            int n = sc.nextInt();
            if (n == 0) {
                break;
            }
            arr[count++] = n;
        }

        int cnt = 0;
        int sum = 0;

        for (int i = 0; i < count; i++) {
            if (arr[i] % 5 == 0) {
                cnt++;
                sum += arr[i];
            }
        }

        double avg = (cnt == 0) ? 0 : (double) sum / cnt;

        System.out.println("Multiples of 5 : " + cnt);
        System.out.println("sum : " + sum);
        System.out.printf("avg : %.1f", avg);

        sc.close();
    }
}