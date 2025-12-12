package daa;

import java.util.*;

public class array5 {

    public array5() {
        
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of words: ");
        int n = sc.nextInt();

        String[] words = new String[n];

        System.out.println("Enter words:");
        for (int i = 0; i < n; i++) {
            words[i] = sc.next();
        }

        System.out.print("Enter custom alphabet order: ");
        String order = sc.next();

        sortWords(words, order);

        System.out.println("Sorted words:");
        for (String w : words) {
            System.out.print(w + " ");
        }

        sc.close();
    }

    public static void sortWords(String[] words, String order) {

        Map<Character, Integer> rank = new HashMap<>();
        for (int i = 0; i < order.length(); i++) {
            rank.put(order.charAt(i), i);
        }

        Arrays.sort(words, (a, b) -> compareWords(a, b, rank));
    }

    public static int compareWords(String a, String b, Map<Character, Integer> rank) {
        int len = Math.min(a.length(), b.length());

        for (int i = 0; i < len; i++) {
            char c1 = a.charAt(i);
            char c2 = b.charAt(i);

            if (c1 != c2) {
                return rank.get(c1) - rank.get(c2);
            }
        }

        return a.length() - b.length();
    }
}

