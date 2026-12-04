package sortingAlgorithms;

public class QuickSort {
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            // Recursively sort elements before and after the partition
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int d = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                d++;
                swap(arr, d, j);
            }
        }

        // Place the pivot right after the last smaller element
        swap(arr, d + 1, high);
        return d + 1;
    }

    // Helper method to swap two elements in the array
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
