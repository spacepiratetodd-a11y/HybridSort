package hybridsort;

public class HybridSort {

    private int threshold;

    public HybridSort(int threshold) {
        this.threshold = threshold;
    }

    public void sort(int[] arr) {
        hybridQuickSort(arr, 0, arr.length - 1);
    }

    private void hybridQuickSort(int[] arr,
                                 int low,
                                 int high) {

        if (low >= high) {
            return;
        }

        int size = high - low + 1;

        if (size <= threshold) {

            InsertionSort insertion =
                    new InsertionSort();

            insertion.sortRange(arr, low, high);

            return;
        }

        int pivot = partition(arr, low, high);

        hybridQuickSort(arr, low, pivot - 1);
        hybridQuickSort(arr, pivot + 1, high);
    }

    private int partition(int[] arr,
                          int low,
                          int high) {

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

    private void swap(int[] arr,
                      int i,
                      int j) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}