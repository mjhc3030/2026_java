package practice08;

import java.util.Scanner;

public class problem09 {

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

        System.out.println(count);

        for (int i = 0; i < count; i++) {
            if (arr[i] % 2 != 0) {
                System.out.print(arr[i] * 2 + " ");
            } else {
                System.out.print(arr[i] / 2 + " ");
            }
        }

        sc.close();
    }
}