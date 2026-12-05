package practice12;

import java.util.Scanner;

public class problem02 {

    static void print(int n) {
        if (n <= 0) {
            return;
        }
        print(n - 2);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        print(n);

        sc.close();
    }
}