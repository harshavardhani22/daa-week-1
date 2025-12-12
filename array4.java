package daa;

import java.util.*;

public class array4 {

    public array4() {
       
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of strings: ");
        int n = sc.nextInt();

        String[] arr = new String[n];

        System.out.println("Enter strings:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }

        List<String> result = sortByFrequency(arr);

        System.out.println("Sorted by frequency:");
        for (String s : result) {
            System.out.print(s + " ");
        }

        sc.close();
    }

    public static List<String> sortByFrequency(String[] arr) {

        Map<String, Integer> freq = new HashMap<>();
        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }

        List<String> list = new ArrayList<>(freq.keySet());

        Collections.sort(list, (a, b) -> {
            int f1 = freq.get(a);
            int f2 = freq.get(b);

            if (f1 != f2) {
                return f1 - f2;  
            } else {
                return a.compareTo(b); 
            }
        });

        return list;
    }
}

