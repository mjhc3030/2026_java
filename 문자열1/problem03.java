package practice13;

import java.util.Scanner;

public class problem03 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                System.out.print((char) (c + 32));
            } else if (c >= 'a' && c <= 'z') {
                System.out.print(c);
            } else if (c >= '0' && c <= '9') {
                System.out.print(c);
            }
        }

        sc.close();
    }
}