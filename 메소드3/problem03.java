package practice12;

import java.util.Scanner;

public class problem03 {

    static int[] memo = new int[101];

    static int f(int n) {
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }
        if (memo[n] != 0) {
            return memo[n];
        }
        memo[n] = (f(n - 1) * f(n - 2)) % 100;
        return memo[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(f(n));

        sc.close();
    }
}