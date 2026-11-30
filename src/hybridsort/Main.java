package hybridsort;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] numbers =
                {34, 12, 90, 7, 55, 21, 4, 18};

        int[] quickArray = numbers.clone();
        int[] insertionArray = numbers.clone();
        int[] hybridArray = numbers.clone();

        Quicksort quick = new Quicksort();
        quick.sort(quickArray);

        InsertionSort insertion =
                new InsertionSort();
        insertion.sort(insertionArray);

        HybridSort hybrid =
                new HybridSort(8);

        hybrid.sort(hybridArray);

        System.out.println(
                "Quick Sort: "
                + Arrays.toString(quickArray));

        System.out.println(
                "Insertion Sort: "
                + Arrays.toString(insertionArray));

        System.out.println(
                "Hybrid Sort: "
                + Arrays.toString(hybridArray));
    }
}