package practice12;

import java.util.Scanner;

public class problem05 {

    static int digitProduct(int n) {
        if (n == 0) {
            return 1;
        }
        int d = n % 10;
        if (d == 0) {
            return digitProduct(n / 10);
        }
        return d * digitProduct(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int product = a * b * c;

        System.out.println(digitProduct(product));

        sc.close();
    }
}