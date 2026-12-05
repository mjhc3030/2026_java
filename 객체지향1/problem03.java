package practice15;

import java.util.Scanner;

public class problem03 {

    static class Rect {
        int x;
        int y;
        int x2;
        int y2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Rect a = new Rect();
        a.x = sc.nextInt();
        a.y = sc.nextInt();
        a.x2 = sc.nextInt();
        a.y2 = sc.nextInt();

        Rect b = new Rect();
        b.x = sc.nextInt();
        b.y = sc.nextInt();
        b.x2 = sc.nextInt();
        b.y2 = sc.nextInt();

        Rect c = new Rect();
        c.x = Math.min(a.x, b.x);
        c.y = Math.min(a.y, b.y);
        c.x2 = Math.max(a.x2, b.x2);
        c.y2 = Math.max(a.y2, b.y2);

        System.out.println(c.x + " " + c.y + " " + c.x2 + " " + c.y2);

        sc.close();
    }
}