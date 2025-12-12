package daa;

import java.util.Arrays;
import java.util.Scanner;

public class array3 {

    public array3() {
       
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements (odd number): ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int median = findMedian(arr);

        System.out.println("Median is: " + median);

        sc.close();
    }

    public static int findMedian(int[] arr) {

        Arrays.sort(arr);

        int mid = arr.length / 2;

        return arr[mid];
    }
}

