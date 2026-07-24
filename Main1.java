package Day11;

import java.util.Scanner;

public class Main1 {

    public static char repeatedCharacter(String s) {
        boolean[] seen = new boolean[26];

        for (char c : s.toCharArray()) {
            if (seen[c - 'a'])
                return c;
            seen[c - 'a'] = true;
        }

        return ' ';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(repeatedCharacter(s));
    }
}
