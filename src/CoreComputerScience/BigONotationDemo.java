package CoreComputerScience;

public class BigONotationDemo {

    // O(1) — Constant Time
    public int constantTimeExample(int[] arr) {
        return arr[0];   // Always in 1 step, no matter the size of arr.
    }


    // O(n) — Linear Time
    // Looping through all elements once.
    public int linearTimeExample(int[] arr) {
        int sum = 0;
        for (int num : arr) {     // Runs n times
            sum += num;
        }
        return sum;
    }


    // O(n²) — Quadratic Time
    // Nested loops over the input
    public void quadraticTimeExample(int n) {
        for (int i = 0; i < n; i++) {            // n times
            for (int j = 0; j < n; j++) {        // n times
                System.out.print("");            // n * n operations
            }
        }
    }


    // O(log n) — Logarithmic Time
    // Binary search divides input size by 2 each step
    public int logarithmicTimeExample(int[] sorted, int target) {
        int left = 0, right = sorted.length - 1;

        while (left <= right) {                     // log n 
            int mid = (left + right) / 2;

            if (sorted[mid] == target) return mid;
            else if (sorted[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }


    // O(n log n) — Linearithmic Time
    // For: Merge Sort, QuickSort 
    public void linearithmicTimeExample(int[] arr) {
        // Calling merge sort
        mergeSort(arr, 0, arr.length - 1);   // n log n
    }

    private void mergeSort(int[] arr, int left, int right) {
        if (left >= right) return;

        int mid = (left + right) / 2;
        mergeSort(arr, left, mid);           // n/2 * log n
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    private void merge(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {        // up to n
            if (arr[i] <= arr[j]) temp[k++] = arr[i++];
            else temp[k++] = arr[j++];
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];

        System.arraycopy(temp, 0, arr, left, temp.length);
    }


    // O(2ⁿ) — Exponential Time
    // For: Fibonacci recursive
    public int exponentialTimeExample(int n) {
        if (n <= 1) return n;
        return exponentialTimeExample(n - 1) + exponentialTimeExample(n - 2);
        // Every call branches into 2 → 2^n growth.
    }


    // O(n!) — Factorial Time
    // For: generating all permutations of n numbers.
    public void factorialTimeExample(int n) {
        boolean[] used = new boolean[n];
        generatePermutations(n, used, "");
    }

    private void generatePermutations(int n, boolean[] used, String current) {
        if (current.length() == n) {
            System.out.println(current);    // n! permutations
            return;
        }

        for (int i = 0; i < n; i++) {       // try all possibilities
            if (!used[i]) {
                used[i] = true;
                generatePermutations(n, used, current + i);  // factorial time
                used[i] = false;
            }
        }
    }
}
