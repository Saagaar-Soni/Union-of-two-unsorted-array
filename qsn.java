
// Union Of two array after sorting it.

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;

public class qsn {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter Size of first Array");
        int m = input.nextInt();
        int[] arrOne = new int[m];

        System.out.println("Enter Elements");
        for (int i = 0; i < m; i++) {
            arrOne[i] = input.nextInt();
        }

        // Sort arrOne using Bubble Sort
        for (int i = 0; i < m - 1; i++) {
            for (int j = 0; j < m - 1 - i; j++) {
                if (arrOne[j] > arrOne[j + 1]) {
                    int temp = arrOne[j];
                    arrOne[j] = arrOne[j + 1];
                    arrOne[j + 1] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(arrOne));

        System.out.println("Enter Size of Second Array");
        int n = input.nextInt();
        int[] arrTwo = new int[n];

        System.out.println("Enter Elements");
        for (int i = 0; i < n; i++) {
            arrTwo[i] = input.nextInt();
        }

        // Sort arrTwo using Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arrTwo[j] > arrTwo[j + 1]) {
                    int temp = arrTwo[j];
                    arrTwo[j] = arrTwo[j + 1];
                    arrTwo[j + 1] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(arrTwo));

        // Find Union
        ArrayList<Integer> list = new ArrayList<>();
        int i = 0;
        int j = 0;

        // Consider both Elements for addition 
        while (i < m && j < n) {
            if (arrOne[i] == arrTwo[j]) {
                // Add elements if list size exist and last element is not equal to previous one
                if (list.size() > 0 && list.get(list.size() - 1) != arrOne[i]) {
                    list.add(arrOne[i]);
                }
                // Add if size is zero for list
                else if (list.size() == 0) {
                    list.add(arrOne[i]);
                }
                i++;
                j++;
            } else if (arrOne[i] < arrTwo[j]) {
                // Add elements if list size exist and last element is not equal to previous one
                if (list.size() > 0 && list.get(list.size() - 1) != arrOne[i]) {
                    list.add(arrOne[i]);
                }
                // Add if size is zero for list
                else if (list.size() == 0) {
                    list.add(arrOne[i]);
                }
                i++;
            } else {
                // Add elements if list size exist and last element is not equal to previous one
                if (list.size() > 0 && list.get(list.size() - 1) != arrTwo[j]) {
                    list.add(arrTwo[j]);
                }
                // Add if size is zero for list
                else if (list.size() == 0) {
                    list.add(arrTwo[j]);
                }
                j++;
            }
        }

        // Add remaining elements of arrOne
        while (i < m) {
            // Add elements if list size exist and last element is not equal to previous one
            if (list.size() > 0 && list.get(list.size() - 1) != arrOne[i]) {
                list.add(arrOne[i]);
            } 
            // Add if size is zero for list
            else if (list.size() == 0) {
                list.add(arrOne[i]);
            }
            i++;
        }

        // Add remaining elements of arrTwo
        while (j < n) {
            // Add elements if list size exist and last element is not equal to previous one
            if (list.size() > 0 && list.get(list.size() - 1) != arrTwo[j]) {
                list.add(arrTwo[j]);
            }
            // Add if size is zero for list
            else if (list.size() == 0) {
                list.add(arrTwo[j]);
            }
            j++;
        }

        System.out.println("Union: " + list);
        input.close();
    }
}

