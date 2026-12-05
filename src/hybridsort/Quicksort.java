package hybridsort;

public class Quicksort {

	/**
	 * Sorts an entire array using the Quicksort algorithm.
	 *
	 * @param arr the array to sort
	 */
    public void sort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    /**
     * Recursively sorts an array by partitioning it around a pivot
     * and sorting the resulting subarrays.
     *
     * @param arr the array being sorted
     * @param low the starting index of the current partition
     * @param high the ending index of the current partition
     */
    private void quickSort(int[] arr, int low, int high) {

        if (low < high) {

            int pivot = partition(arr, low, high);

            quickSort(arr, low, pivot - 1);
            quickSort(arr, pivot + 1, high);
        }
    }

    /**
     * Partitions the array around a pivot value and returns the
     * pivot's final position. The middle element is selected as
     * the pivot and moved to the end of the partition before
     * sorting.
     *
     * @param arr the array being partitioned
     * @param low the starting index of the partition
     * @param high the ending index of the partition
     * @return the final index of the pivot
     */
    private int partition(int[] arr, int low, int high) {

        // Find middle element
        int middle = (low + high) / 2;

        // Move middle element to the end
        swap(arr, middle, high);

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
     * @param *rr the array containing the elements
     * @param i the index of the fir*t element
     * @param j the index of*the second element
     */
    private void swap(int[] arr, int i, int j) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}