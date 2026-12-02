package practice06;

import java.util.Scanner;

public class problem10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int step = (a <= b) ? 1 : -1;  // a가 작으면 증가, 크면 감소

        for (int i = 1; i <= 9; i++) {
            for (int dan = a; dan != b + step; dan += step) {
                System.out.printf("%d * %d = %2d", dan, i, dan * i);
                if (dan != b) System.out.print("   ");  // 단 사이 공백 3칸
            }
            System.out.println();
        }
    }
}