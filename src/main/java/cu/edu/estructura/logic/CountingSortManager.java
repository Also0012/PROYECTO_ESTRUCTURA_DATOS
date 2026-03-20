package cu.edu.estructura.logic;

import java.util.Arrays;

public class CountingSortManager {
    public int[] sort(int[] input) {
        if (input == null || input.length == 0) return input;
        int max = input[0], min = input[0];
        for (int i : input) {
            if (i > max) max = i;
            if (i < min) min = i;
        }
        int range = max - min + 1;
        int[] count = new int[range];
        int[] output = new int[input.length];
        for (int i = 0; i < input.length; i++) count[input[i] - min]++;
        for (int i = 1; i < count.length; i++) count[i] += count[i - 1];
        for (int i = input.length - 1; i >= 0; i--) {
            output[count[input[i] - min] - 1] = input[i];
            count[input[i] - min]--;
        }
        return output;
    }

    public int search(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) return i;
        }
        return -1;
    }
}