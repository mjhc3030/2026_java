package practice15;

import java.util.Scanner;

public class problem04 {

    static class Body {
        double height;
        double weight;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Body father = new Body();
        father.height = sc.nextDouble();
        father.weight = sc.nextDouble();

        Body mother = new Body();
        mother.height = sc.nextDouble();
        mother.weight = sc.nextDouble();

        Body student = new Body();
        student.height = (father.height + mother.height) / 2 + 5;
        student.weight = (father.weight + mother.weight) / 2 - 4.5;

        System.out.println("height : " + (int) student.height + "cm");
        System.out.printf("weight : %.1fkg%n", student.weight);

        sc.close();
    }
}