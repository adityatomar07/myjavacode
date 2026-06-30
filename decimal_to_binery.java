package DSA.function;

import java.util.Scanner;

public class decimal_to_binery {
    public static void decToBin(int decNum) {
        int pow = 0;
        int myNum = decNum;
        int binNum = 0;
        while (decNum > 0) {
            int rem = decNum % 2;
            binNum = binNum + (rem * (int) Math.pow(10, pow));

            pow++;

            decNum = decNum / 2;

        }
        System.out.println("binary of " + myNum + "=" + binNum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choise = 1;
        while (choise == 1) {

            System.out.println("enetr the Decimal number : ");
            int inputNum = sc.nextInt();
            decToBin(inputNum);
            System.out.println("enetr the (1 for YES or 0 for NO)");
            choise = sc.nextInt();

        }
        sc.close();

    }

}
