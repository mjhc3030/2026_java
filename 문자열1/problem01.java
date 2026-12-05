package practice13;

import java.util.Scanner;

public class problem01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char a = sc.next().charAt(0);
        char b = sc.next().charAt(0);

        int sum = a + b;
        int diff = Math.abs(a - b);

        System.out.println(sum + " " + diff);

        sc.close();
    }
}