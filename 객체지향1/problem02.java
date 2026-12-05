package practice15;

import java.util.Scanner;

public class problem02 {

    static class Person {
        String name;
        String tel;
        String addr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Person[] arr = new Person[3];

        for (int i = 0; i < 3; i++) {
            arr[i] = new Person();
            arr[i].name = sc.next();
            arr[i].tel = sc.next();
            arr[i].addr = sc.next();
        }

        Person first = arr[0];

        for (int i = 1; i < 3; i++) {
            if (arr[i].name.compareTo(first.name) < 0) {
                first = arr[i];
            }
        }

        System.out.println("name : " + first.name);
        System.out.println("tel : " + first.tel);
        System.out.println("addr : " + first.addr);

        sc.close();
    }
}