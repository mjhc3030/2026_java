package practice15;

import java.util.Scanner;

public class problem01 {

    static class Person {
        String name;
        String tel;
        String addr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Person p = new Person();
        p.name = sc.next();
        p.tel = sc.next();
        p.addr = sc.next();

        System.out.println("name : " + p.name);
        System.out.println("tel : " + p.tel);
        System.out.println("addr : " + p.addr);

        sc.close();
    }
}