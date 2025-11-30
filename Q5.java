import java.util.Scanner;

class HeapSort {

    
    static void heapify(int arr[], int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest])
            largest = left;
        if (right < n && arr[right] > arr[largest])
            largest = right;

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    
    static void heapSortIncreasing(int arr[]) {
        int n = arr.length;

        
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);

        
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    
    static void heapSortDecreasing(int arr[]) {
        heapSortIncreasing(arr);
        int n = arr.length;
        for (int i = 0; i < n / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = temp;
        }
    }

    static void printArray(int arr[]) {
        for (int x : arr)
            System.out.print(x + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr1[] = new int[n];
        for (int i = 0; i < n; i++)
            arr1[i] = sc.nextInt();

        int arr2[] = new int[n];
        for (int i = 0; i < n; i++)
            arr2[i] = arr1[i];

        heapSortIncreasing(arr1);
        System.out.print("Heapsort Increasing: ");
        printArray(arr1);

        heapSortDecreasing(arr2);
        System.out.print("Heapsort Decreasing: ");
        printArray(arr2);
        sc.close();
    }
}

