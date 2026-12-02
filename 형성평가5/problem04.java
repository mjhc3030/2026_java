package practice05;

import java.util.Scanner;

public class problem04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 0;

        while (true) {
            int n = sc.nextInt();
            if (n == 0) break;

            if (n % 3 != 0 && n % 5 != 0) {
                a++;
            }
        }

        System.out.println(a);
    }
}