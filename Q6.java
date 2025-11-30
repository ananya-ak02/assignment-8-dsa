class PriorityQueueHeap {

    static class MaxHeap {
        int[] heap;
        int size;
        int capacity;

        MaxHeap(int cap) {
            capacity = cap;
            heap = new int[cap];
            size = 0;
        }

        boolean isEmpty() {
            return size == 0;
        }

        void insert(int key) {
            if (size == capacity) {
                System.out.println("Heap is full, cannot insert");
                return;
            }
            heap[size] = key;
            int i = size;
            size++;

            // bubble up
            while (i != 0 && heap[(i - 1) / 2] < heap[i]) {
                int temp = heap[i];
                heap[i] = heap[(i - 1) / 2];
                heap[(i - 1) / 2] = temp;
                i = (i - 1) / 2;
            }
        }

        int getMax() {
            if (size == 0) {
                System.out.println("Heap is empty");
                return -1;
            }
            return heap[0];
        }

        int extractMax() {
            if (size == 0) {
                System.out.println("Heap is empty");
                return -1;
            }
            int root = heap[0];
            heap[0] = heap[size - 1];
            size--;
            heapify(0);
            return root;
        }

        void heapify(int i) {
            int largest = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < size && heap[left] > heap[largest])
                largest = left;
            if (right < size && heap[right] > heap[largest])
                largest = right;

            if (largest != i) {
                int temp = heap[i];
                heap[i] = heap[largest];
                heap[largest] = temp;
                heapify(largest);
            }
        }

        void printHeap() {
            for (int i = 0; i < size; i++)
                System.out.print(heap[i] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        MaxHeap pq = new MaxHeap(20);

        pq.insert(10);
        pq.insert(40);
        pq.insert(20);
        pq.insert(5);
        pq.insert(60);

        System.out.print("Priority queue (heap array): ");
        pq.printHeap();

        System.out.println("Current max: " + pq.getMax());
        System.out.println("Extract max: " + pq.extractMax());

        System.out.print("After extract: ");
        pq.printHeap();
    }
}

