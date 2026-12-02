package practice08;

import java.util.Scanner;

public class problem04 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[100];
        int count = 0;

        while (count < 100) {
            int n = sc.nextInt();
            if (n == -1) {
                break;
            }
            arr[count++] = n;
        }

        int start = (count >= 3) ? count - 3 : 0;

        for (int i = start; i < count; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}