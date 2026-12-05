package practice13;

import java.util.Scanner;

public class problem02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String word = sc.next();

        System.out.println(word.substring(0, 5));

        sc.close();
    }
}