import java.util.Arrays;

/**
 * SortExample - Demonstrates Quick Sort and Merge Sort algorithms.
 *
 * @author 202220285
 * @version 1.0
 */
public class SortExample {

    /**
     * The main method demonstrates sorting using Quick Sort and Merge Sort.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {

        // Unsorted integer array for Quick Sort
        Integer[] array1 = new Integer[] {12, 13, 24, 10, 3, 6, 90, 70};

        // Unsorted integer array for Merge Sort
        int[] array2 = {2, 6, 3, 5, 1};

        // Sort array1 using Quick Sort
        quickSort(array1, 0, array1.length - 1);

        // Verify sorted array1
        System.out.println(Arrays.toString(array1));

        // Sort array2 using Merge Sort
        mergeSort(array2, array2.length);

        // Verify sorted array2
        System.out.println(Arrays.toString(array2));
    }

    /**
     * Sorts an array of integers using the Quick Sort algorithm.
     *
     * @param arr  The array to be sorted.
     * @param low  The starting index.
     * @param high The ending index.
     */
    public static void quickSort(Integer[] arr, int low, int high) {

        // Check for empty or null array
        if (arr == null || arr.length == 0) {
            return;
        }

        if (low >= high) {
            return;
        }

        // Get the pivot element from the middle of the list
        int middle = low + (high - low) / 2;
        int pivot = arr[middle];

        // Make left < pivot and right > pivot
        int i = low;
        int j = high;

        while (i <= j) {

            // Check until all values on left side are lower than pivot
            while (arr[i] < pivot) {
                i++;
            }

            // Check until all values on right side are greater than pivot
            while (arr[j] > pivot) {
                j--;
            }

            // Compare values from both sides and swap if needed
            if (i <= j) {
                swap(arr, i, j);
                i++;
                j--;
            }
        }

        // Recursively sort the two sub-arrays
        if (low < j) {
            quickSort(arr, low, j);
        }

        if (high > i) {
            quickSort(arr, i, high);
        }
    }

    /**
     * Swaps two elements in an integer array.
     *
     * @param array The array containing elements to swap.
     * @param x     Index of the first element.
     * @param y     Index of the second element.
     */
    public static void swap(Integer[] array, int x, int y) {
        int temp = array[x];
        array[x] = array[y];
        array[y] = temp;
    }

    /**
     * Sorts an array of integers using the Merge Sort algorithm.
     *
     * @param a The array to be sorted.
     * @param n The length of the array.
     */
    public static void mergeSort(int[] a, int n) {

        if (n < 2) {
            return;
        }

        int mid = n / 2;
        int[] left = new int[mid];
        int[] right = new int[n - mid];

        // Fill left sub-array
        for (int i = 0; i < mid; i++) {
            left[i] = a[i];
        }

        // Fill right sub-array
        for (int i = mid; i < n; i++) {
            right[i - mid] = a[i];
        }

        // Recursively sort both halves
        mergeSort(left, mid);
        mergeSort(right, n - mid);

        // Merge the sorted halves
        merge(a, left, right, mid, n - mid);
    }

    /**
     * Merges two sorted sub-arrays into a single sorted array.
     *
     * @param a     The destination array.
     * @param left  The left sorted sub-array.
     * @param right The right sorted sub-array.
     * @param leftSize  The size of the left sub-array.
     * @param rightSize The size of the right sub-array.
     */
    public static void merge(int[] a, int[] left, int[] right, int leftSize, int rightSize) {

        int i = 0;
        int j = 0;
        int k = 0;

        // Merge elements in sorted order
        while (i < leftSize && j < rightSize) {
            if (left[i] <= right[j]) {
                a[k++] = left[i++];
            } else {
                a[k++] = right[j++];
            }
        }

        // Copy remaining elements from left
        while (i < leftSize) {
            a[k++] = left[i++];
        }

        // Copy remaining elements from right
        while (j < rightSize) {
            a[k++] = right[j++];
        }
    }

    /**
     * Checks whether an integer array is sorted in ascending order.
     *
     * @param x The array to check.
     * @return {@code true} if the array is sorted, {@code false} otherwise.
     */
    private static boolean isSorted(int[] x) {
        for (int i = 0; i < x.length - 1; i++) {
            if (x[i] > x[i + 1]) {
                return false;
            }
        }
        return true;
    }
}
