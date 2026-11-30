package hybridsort;

import java.util.Arrays;
import java.util.Random;

public class Main {

    private static final int[] THRESHOLDS = {4, 8, 16, 32};

    private static final int[] SIZES = {100, 1000, 10000};

    public static void main(String[] args) {

        for (int size : SIZES) {

            testPattern("Random", createRandomArray(size));

            testPattern("Sorted", createSortedArray(size));

            testPattern("Reverse Sorted", createReverseArray(size));

            testPattern("Nearly Sorted", createNearlySortedArray(size));
        }
    }

    private static void testPattern(String pattern, int[] original) {

        System.out.println("\n=================================");
        System.out.println("Pattern: " + pattern);
        System.out.println("Size: " + original.length);
        System.out.println("=================================");

        runQuickSort(original);

        runInsertionSort(original);

        for (int threshold : THRESHOLDS) {

            runHybridSort(original, threshold);
        }
    }

    private static void runQuickSort(int[] original) {

        int[] copy = original.clone();

        System.out.println("\nQUICKSORT");

        if (copy.length <= 100) {

            System.out.println("Before: " + Arrays.toString(copy));
        }

        Quicksort quick = new Quicksort();

        long start = System.nanoTime();

        quick.sort(copy);

        long end = System.nanoTime();

        if (copy.length <= 100) {

            System.out.println("After:  " + Arrays.toString(copy));
        }

        System.out.println("NanoTime: " + (end - start));

        verifySorted(copy);
    }

    private static void runInsertionSort(int[] original) {

        int[] copy = original.clone();

        System.out.println("\nINSERTION SORT");

        if (copy.length <= 100) {

            System.out.println("Before: " + Arrays.toString(copy));
        }

        InsertionSort insertion = new InsertionSort();

        long start = System.nanoTime();

        insertion.sort(copy);

        long end = System.nanoTime();

        if (copy.length <= 100) {

            System.out.println("After:  " + Arrays.toString(copy));
        }

        System.out.println("NanoTime: " + (end - start));

        verifySorted(copy);
    }

    private static void runHybridSort(int[] original, int threshold) {

        int[] copy = original.clone();

        System.out.println("\nHYBRID SORT (Threshold " + threshold + ")");

        if (copy.length <= 100) {

            System.out.println("Before: " + Arrays.toString(copy));
        }

        HybridSort hybrid = new HybridSort(threshold);

        long start = System.nanoTime();

        hybrid.sort(copy);

        long end = System.nanoTime();

        if (copy.length <= 100) {

            System.out.println("After:  " + Arrays.toString(copy));
        }

        System.out.println("NanoTime: " + (end - start));

        verifySorted(copy);
    }

    private static void verifySorted(int[] arr) {

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < arr[i - 1]) {

                throw new RuntimeException("Array not sorted!");
            }
        }
    }

    private static int[] createRandomArray(int size) {

        Random random = new Random();

        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {

            arr[i] = random.nextInt(100000);
        }

        return arr;
    }

    private static int[] createSortedArray(int size) {

        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {

            arr[i] = i;
        }

        return arr;
    }

    private static int[] createReverseArray(int size) {

        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {

            arr[i] = size - i;
        }

        return arr;
    }

    private static int[] createNearlySortedArray(int size) {

        int[] arr = createSortedArray(size);

        Random random = new Random();

        int swaps = Math.max(1, size / 20);

        for (int i = 0; i < swaps; i++) {

            int a = random.nextInt(size);

            int b = random.nextInt(size);

            int temp = arr[a];

            arr[a] = arr[b];

            arr[b] = temp;
        }

        return arr;
    }
}