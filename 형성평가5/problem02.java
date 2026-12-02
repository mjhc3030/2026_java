package practice05;

import java.util.Scanner;

public class problem02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int odd = 0, even = 0;

        while (true) {
            int n = sc.nextInt();
            if (n == 0) break;

            if (n % 2 == 1) odd++;
            else even++;
        }

        System.out.println("odd : " + odd);
        System.out.println("even : " + even);
    }
}