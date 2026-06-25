package DSA.loop;

import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        int i = 1;
        int fact = 1;
        System.out.println("Enter the number : ");
        num = sc.nextInt();
        while (i <= num) {

            fact *= i;
            i++;

        }
        System.out.println("factorial : " + fact);
    }
}
