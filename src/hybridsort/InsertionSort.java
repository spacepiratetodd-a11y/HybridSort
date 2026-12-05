package hybridsort;

public class InsertionSort {

	/**
	 * Sorts an entire array using the Insertion Sort algorithm.
	 *
	 * @param arr the array to sort
	 */
    public void sort(int[] arr) {

        for (int i = 1; i < arr.length; i++) {

            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {

                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    /**
     * Sorts a specified range of an array using the Insertion Sort algorithm.
     * This method is used by Hybrid Sort when subarrays become small enough
     * to switch from Quicksort to Insertion Sort.
     *
     * @param arr the array containing the range to sort
     * @param low the starting index of the range
     * @param high the ending index of the range
     */
    public void sortRange(int[] arr, int low, int high) {

        for (int i = low + 1; i <= high; i++) {

            int key = arr[i];
            int j = i - 1;

            while (j >= low && arr[j] > key) {

                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }
}