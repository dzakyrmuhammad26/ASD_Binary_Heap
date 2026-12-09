package binaryHeap;

class BinaryHeap{
	int heapSize;
	int[] heap;
	
	public BinaryHeap(int maxSizeArray) {
		heapSize = 0;
		heap = new int[maxSizeArray];
	}
	
	public boolean isEmpty() {
		return heapSize == 0;
	}
	
	public boolean isFull() {
		return heapSize == heap.length;
	}
	
	public int index_parent(int i) { // mengetahui index ortu
		return (i-1)/2;
	}
	
	public int index_child (int i, int k) { // Mengetahui index anak
		return 2 * i + k;
	}
	
	public void percolateUp(int childIdx) {
		int temp = heap[childIdx];
		
		while(childIdx > 0 && temp < heap[index_parent(childIdx)]) {
			heap[childIdx] = heap[index_parent(childIdx)];
			childIdx = index_parent(childIdx);
		}
		
		heap[childIdx] = temp;
	}
	
	public void insert(int x) {
		if(isFull()) {
			System.out.println("Benary Heap Penuh");
		}
		heap[heapSize] = x;
		percolateUp(heapSize++);
	}
	
	public int minimum_child(int index) {
		int minChild = index_child(index, 1);
		int k = 2;
		int child_2 = index_child(index, k);
		while((k <= 2) && child_2 < heapSize) {
			if(heap[child_2]<heap[minChild]) {
				minChild = child_2;
			}
			k++;
		}
		return minChild;
	}
	
	
}

public class MinHeap {

}
