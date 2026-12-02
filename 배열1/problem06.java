package practice08;

import java.util.Scanner;

public class problem06 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] arr = {'J', 'U', 'N', 'G', 'O', 'L'};

        char ch = sc.next().charAt(0);

        int pos = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == ch) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("none");
        } else {
            System.out.println(pos);
        }

        sc.close();
    }
}