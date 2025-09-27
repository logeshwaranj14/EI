package strategy;

import java.util.*;

public class QuickSort implements SortStrategy {
    public List<Integer> sort(List<Integer> numbers) {
        List<Integer> arr = new ArrayList<>(numbers);
        quickSort(arr, 0, arr.size() - 1);
        return arr;
    }

    private void quickSort(List<Integer> arr, int left, int right) {
        if (left >= right) return;
        int pivot = arr.get((left + right) / 2);
        int i = left, j = right;
        while (i <= j) {
            while (arr.get(i) < pivot) i++;
            while (arr.get(j) > pivot) j--;
            if (i <= j) {
                Collections.swap(arr, i, j);
                i++; j--;
            }
        }
        quickSort(arr, left, j);
        quickSort(arr, i, right);
    }
}