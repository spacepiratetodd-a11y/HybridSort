package hybridsort;

import java.util.Random;

public class Main {

    private static final int[] THRESHOLDS = {4, 8, 16, 32};
    private static final int[] SIZES = {100, 1000, 10000};

    public static void main(String[] args) {
    	
    	// I created a method specifically for testing the edge case requirements
    	testEdgeCases();
    	
        for (int size : SIZES) {

            testPattern("Random", createRandomArray(size));
            testPattern("Nearly Sorted", createNearlySortedArray(size));
        }
    }
    
    /**
     * Tests all sorting algorithms against a specified input pattern.
     *
     * @param pattern the name of the input pattern being tested
     * @param original the array to sort
     */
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

    /**
     * Runs Quicksort on a copy of the input array and measures execution time.
     *
     * @param original the array to sort
     */
    private static void runQuickSort(int[] original) {

        int[] copy = original.clone();

        Quicksort quick = new Quicksort();

        long start = System.nanoTime();
        quick.sort(copy);
        long end = System.nanoTime();

        verifySorted(copy);

        System.out.println("Quicksort:        " + (end - start) + " ns");
    }

    /**
     * Runs Insertion Sort on a copy of the input array and measures execution time.
     *
     * @param original the array to sort
     */
    private static void runInsertionSort(int[] original) {

        int[] copy = original.clone();

        InsertionSort insertion = new InsertionSort();
        
        // long used as a stop-watch on each sort/array size
        long start = System.nanoTime();
        insertion.sort(copy);
        long end = System.nanoTime();

        verifySorted(copy);

        System.out.println("Insertion Sort:   " + (end - start) + " ns");
    }

    /**
     * Runs Hybrid Sort on a copy of the input array and measures execution time.
     *
     * @param original the array to sort
     * @param threshold the threshold at which Hybrid Sort switches
     *                  from Quicksort to Insertion Sort
     */
    private static void runHybridSort(int[] original, int threshold) {

        int[] copy = original.clone();

        HybridSort hybrid = new HybridSort(threshold);

        long start = System.nanoTime();
        hybrid.sort(copy);
        long end = System.nanoTime();

        verifySorted(copy);

        System.out.println("Hybrid (T=" + threshold + "):  " + (end - start) + " ns");
    }

    /**
     * Verifies that an array is sorted in ascending order.
     *
     * @param arr the array to verify
     * @throws RuntimeException if the array is not sorted
     */
    private static void verifySorted(int[] arr) {

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < arr[i - 1]) {
                throw new RuntimeException("Array not sorted!");
            }
        }
    }

    /**
     * Creates an array of random integers.
     *
     * @param size the size of the array
     * @return a randomly generated array
     */
    private static int[] createRandomArray(int size) {

        Random random = new Random();

        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(100000);
        }

        return arr;
    }

    /**
     * Creates a sorted array in ascending order. Used to simplify
     * Creating a nearly sorted array
     *
     * @param size the size of the array
     * @return a sorted array
     */
    private static int[] createSortedArray(int size) {

        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = i;
        }

        return arr;
    }

    /**
     * Creates a nearly sorted array by performing a small number
     * of random swaps on a sorted array.
     *
     * @param size the size of the array
     * @return a nearly sorted array
     */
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
    
    /**
     * Runs edge-case tests on empty arrays, single-element arrays,
     * and arrays containing duplicate values.
     */
    private static void testEdgeCases() {

        System.out.println("Testing edge cases...");

        int[] empty = {};
        int[] single = {42};
        int[] duplicates = {5, 3, 5, 1, 5, 2, 5};

        new Quicksort().sort(empty);
        new Quicksort().sort(single);
        new Quicksort().sort(duplicates.clone());

        new InsertionSort().sort(empty);
        new InsertionSort().sort(single);
        new InsertionSort().sort(duplicates.clone());

        new HybridSort(16).sort(empty);
        new HybridSort(16).sort(single);
        new HybridSort(16).sort(duplicates.clone());

        System.out.println("Edge case tests passed.\n");
    }
}