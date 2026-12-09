package binaryHeap;

public class FixHeap {
	
	void fixBinaryHeap(int array[], int n, int i) {
		int max = i;
		int l = 2*i + 1;
		int r = 2*i + 2;
		
		if(l < n && array[l] > array[max]) {
			max = 1;
		}
		if(r < n && array[r] > array[max]) {
			max = r;
		}
		if(max != i) {
			int tukar = array[i];
			array[i] = tukar;
			array[max] = tukar;
			
			fixBinaryHeap(array, n, max);
		}
		
	}
	
	void buildHeap(int array[]) {
		int n = array.length;
		for(int i = n; i >= 0; i--) {
			fixBinaryHeap(array, n, i);
		}
	}
	
	void printHeap(int array[]) {
		int n = array.length;
		for(int i = 0; i<n; i++) {
			System.out.println(array[i] + " ");
		}
		System.out.println();
	}

}
