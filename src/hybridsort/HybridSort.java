package hybridsort;

public class HybridSort {

    private int threshold;

    /**
     * Creates a Hybrid Sort with the specified threshold.
     *
     * @param threshold the subarray size at which the algorithm
     *                  switches from Quicksort to Insertion Sort
     */
    public HybridSort(int threshold) {
        this.threshold = threshold;
    }

    /**
     * Sorts an array using the Hybrid Sort algorithm.
     *
     * @param arr the array to sort
     */
    public void sort(int[] arr) {
        hybridQuickSort(arr, 0, arr.length - 1);
    }

    /**
     * Recursively sorts an array using Quicksort and switches
     * to Insertion Sort when the subarray size falls below
     * the threshold.
     *
     * @param arr the array being sorted
     * @param low the starting index
     * @param high the ending index
     */
    private void hybridQuickSort(int[] arr, int low, int high) {

        if (low >= high) {
            return;
        }

        int size = high - low + 1;

        if (size <= threshold) {

            InsertionSort insertion = new InsertionSort();

            insertion.sortRange(arr, low, high);

            return;
        }

        int pivot = partition(arr, low, high);

        hybridQuickSort(arr, low, pivot - 1);
        hybridQuickSort(arr, pivot + 1, high);
    }

    /**
     * Partitions the array around a pivot element and returns
     * the pivot's final position.
     *
     * @param arr the array being partitioned
     * @param low the starting index
     * @param high the ending index
     * @return the final index of the pivot
     */
    private int partition(int[] arr, int low, int high) {

        int pivot = arr[high];

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] <= pivot) {

                i++;

                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);

        return i + 1;
    }

    /**
     * Swaps two elements in an array.
     *
     * @param arr the array containing the elements
     * @param i the index of the first element
     * @param j the index of the second element
     */
    private void swap(int[] arr, int i, int j) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}