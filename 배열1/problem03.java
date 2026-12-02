package practice08;

import java.util.Scanner;

public class problem03 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];

        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        int odd = 0;
        int even = 0;

        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                odd += arr[i];
            } else {
                even += arr[i];
            }
        }

        System.out.println("odd : " + odd);
        System.out.println("even : " + even);

        sc.close();
    }
}