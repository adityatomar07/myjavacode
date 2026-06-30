package DSA.function;

import java.util.Scanner;

public class binery_to_decimmal {
    public static void binToDecimal(int binNum) {
        int pow = 0;
        int decNum = 0;
        int myNum = binNum;
        while (binNum > 0) {
            int lastDigit = binNum % 10;
            decNum = decNum + (lastDigit * (int) Math.pow(2, pow));
            pow++;
            binNum = binNum / 10;

        }
        System.out.println("decimal : " + myNum + "=" + decNum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the binery number : ");
        int inputNum = sc.nextInt();
        binToDecimal(inputNum);
        sc.close();

    }
}
