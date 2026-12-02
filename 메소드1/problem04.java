package practice10;

import java.util.Scanner;

public class problem04 {

    static int diffSquare(int a, int b) {
        if (a > b) {
            return a * a - b * b;
        } else {
            return b * b - a * a;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println(diffSquare(a, b));

        sc.close();
    }
}