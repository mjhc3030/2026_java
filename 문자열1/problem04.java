package practice13;

import java.util.Scanner;

public class problem04 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String word = sc.next();
        char ch = sc.next().charAt(0);

        int pos = -1;

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == ch) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("No");
        } else {
            System.out.println(pos);
        }

        sc.close();
    }
}