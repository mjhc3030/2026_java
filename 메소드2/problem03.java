package practice11;

import java.util.Scanner;

public class problem03 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        StringBuilder sb = new StringBuilder();

        for (long d = 1; d * d <= n; d++) {
            if (n % d == 0) {
                sb.append(d).append(" ");
            }
        }

        System.out.println(sb.toString().trim());

        sc.close();
    }
}