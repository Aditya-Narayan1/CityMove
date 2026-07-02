package ds;

public class MaxHeap {

    HeapNode[] heap;
    int size;

    public MaxHeap(int capacity){

        heap = new HeapNode[capacity];
        size = 0;
    }

    public void insert(HeapNode node){

        heap[size] = node;

        int current = size;

        while(current > 0 &&
                heap[current].passengers >
                heap[(current-1)/2].passengers){

            HeapNode temp = heap[current];

            heap[current] = heap[(current-1)/2];

            heap[(current-1)/2] = temp;

            current = (current-1)/2;
        }

        size++;
    }
}