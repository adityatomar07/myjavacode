package DSA.pattern_basics;

public class left_triangle_patter_for_charf {
    public static void main(String[] args) {
        char ch = 'A';
        int n = 4;
        int i;
        int j;
        for (i = 1; i <= n; i++) {
            for (j = 1; j <= i; j++) {
                System.out.print(ch);
                ch++;

            }
            System.out.println();
        }

    }
}
