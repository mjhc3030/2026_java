package practice05;

import java.util.Scanner;

public class problem03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0, cnt = 0;

        while (true) {
            int n = sc.nextInt();
            if (n < 0 || n > 100) break;  // 범위를 벗어나면 종료

            sum += n;
            cnt++;
        }

        double avg = (double) sum / cnt;
        System.out.println("sum : " + sum);
        System.out.printf("avg : %.1f\n", avg);
    }
}