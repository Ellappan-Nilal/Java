package solve_problems.Infosys;

import java.util.Scanner;

class Largest {
    static int large(int a, int b) {
        return (a >= b) ? a : b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(large(10, 8));
        sc.close();
    }
}