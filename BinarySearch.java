import java.util.Arrays;

public class BinarySearch {
    // Search [low, high) for the first value >= key.
    private static int lowerBound(int[] sorted, long key) {
        int low = 0;
        int high = sorted.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (sorted[mid] < key) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    static int firstMatch(int[] sorted, int target) {
        int first = lowerBound(sorted, target);
        return first < sorted.length && sorted[first] == target ? first : -1;
    }

    static int[] equalRangeInclusive(int[] sorted, int target) {
        int first = firstMatch(sorted, target);
        if (first == -1) return new int[] {-1, -1};
        int afterLast = lowerBound(sorted, (long) target + 1);
        return new int[] {first, afterLast - 1};
    }

    // Each hour can be spent on one pile. Find the smallest feasible speed.
    static int minimumEatingSpeed(int[] piles, int hours) {
        if (piles.length == 0 || hours < piles.length) {
            throw new IllegalArgumentException("Provide piles and at least one hour per pile");
        }
        int high = 0;
        for (int pile : piles) {
            if (pile <= 0) throw new IllegalArgumentException("Pile sizes must be positive");
            high = Math.max(high, pile);
        }
        int low = 1;
        while (low < high) {
            int speed = low + (high - low) / 2;
            long needed = 0;
            for (int pile : piles) {
                needed += 1 + (pile - 1) / speed;
            }
            if (needed <= hours) {
                high = speed;
            } else {
                low = speed + 1;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        int[] sorted = {1, 3, 3, 3, 8};
        System.out.println(firstMatch(sorted, 8));
        System.out.println(Arrays.toString(equalRangeInclusive(sorted, 3)));
        System.out.println(minimumEatingSpeed(new int[] {3, 6, 7, 11}, 8));
    }
}
