package practice11;

import java.util.Scanner;

public class problem02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        int count = 1;

        for (int i = 0; i < t; i++) {
            count *= 3;
        }

        System.out.println(count);

        sc.close();
    }
}