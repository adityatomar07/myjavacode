package DSA.function;

import java.util.Scanner;

public class binomial_cofficent {
    public static int factorial(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++) {
            f = f * i;
        }
        return f;
    }

    // binomial cofficent formula = n!/r!(n-r)!
    public static int binCoeff(int n, int r) {
        int fac_n = factorial(n);
        int fac_r = factorial(r);
        int fac_nmr = factorial(n - r);
        int binCoeff = fac_n / (fac_r * fac_nmr);
        return binCoeff;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number n : ");
        int input_n = sc.nextInt();
        System.out.println("Enter the number r : ");
        int input_r = sc.nextInt();

        System.out.println("Binomial coefficent : " + binCoeff(input_n, input_r));

    }
}
