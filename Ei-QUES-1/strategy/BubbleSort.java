package strategy;

import java.util.*;

public class BubbleSort implements SortStrategy {
    public List<Integer> sort(List<Integer> numbers) {
        List<Integer> arr = new ArrayList<>(numbers);
        for (int i = 0; i < arr.size(); i++) {
            for (int j = 1; j < arr.size() - i; j++) {
                if (arr.get(j - 1) > arr.get(j)) {
                    Collections.swap(arr, j - 1, j);
                }
            }
        }
        return arr;
    }
}