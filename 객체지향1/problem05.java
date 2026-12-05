package practice15;

import java.util.Scanner;

public class problem05 {

    static class Student {
        String name;
        int kor;
        int eng;
        int math;
        int total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Student[] arr = new Student[n];

        for (int i = 0; i < n; i++) {
            arr[i] = new Student();
            arr[i].name = sc.next();
            arr[i].kor = sc.nextInt();
            arr[i].eng = sc.nextInt();
            arr[i].math = sc.nextInt();
            arr[i].total = arr[i].kor + arr[i].eng + arr[i].math;
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j].total < arr[j + 1].total) {
                    Student temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.println(arr[i].name + " " + arr[i].kor + " " + arr[i].eng + " "
                    + arr[i].math + " " + arr[i].total);
        }

        sc.close();
    }
}