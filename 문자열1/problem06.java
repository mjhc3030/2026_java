package practice13;

import java.util.Scanner;

public class problem06 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StringBuilder sb = new StringBuilder(sc.next());

        while (sb.length() > 1) {
            int pos = sc.nextInt();

            if (pos >= sb.length()) {
                sb.deleteCharAt(sb.length() - 1);
            } else {
                sb.deleteCharAt(pos - 1);
            }

            System.out.println(sb);
        }

        sc.close();
    }
}