package Day11;

import java.util.Scanner;

public class Main2 {

    public static String categorizeBox(int length, int width, int height, int mass) {

        boolean bulky = (length >= 10000 || width >= 10000 || height >= 10000
                || (long) length * width * height >= 1000000000L);

        boolean heavy = mass >= 100;

        if (bulky && heavy)
            return "Both";
        if (bulky)
            return "Bulky";
        if (heavy)
            return "Heavy";
        return "Neither";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int length = sc.nextInt();
        int width = sc.nextInt();
        int height = sc.nextInt();
        int mass = sc.nextInt();

        System.out.println(categorizeBox(length, width, height, mass));
    }
}
