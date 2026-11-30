package hybridsort;

public class InsertionSort {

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