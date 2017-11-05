# Binary search in Java

**Exact match.** Given integers sorted in ascending order, find the first index whose value is at least the target. Check that index for equality. For an empty array or a missing target, return `-1`.

**First and last match.** In `[1, 3, 3, 3, 8]`, the first value at least 3 is at index 1. The first value greater than 3 is at index 4. The inclusive range for 3 is therefore `[1, 3]`. A missing target returns `[-1, -1]`.

**Search over possible answers.** Find the slowest whole-number eating speed that finishes a set of positive banana piles within the allotted hours. Each hour can be spent on one pile. For piles `[3, 6, 7, 11]`, speed 3 takes 10 hours and speed 4 takes 8. Because every faster speed also meets the 8-hour deadline, binary search can find the first feasible speed. The piles can be in any order.

## Big O complexity

| Operation | Time | Extra space |
| --- | --- | --- |
| Exact match in n sorted integers | O(log n) | O(1) |
| First and last match in n sorted integers | O(log n) | O(1) |
| Minimum speed for n piles with largest pile M | O(n log(M + 1)) | O(1) |

The boundary searches halve the candidate interval each iteration. For minimum speed, testing one candidate requires a scan of the piles.

## Run

```sh
javac BinarySearch.java
java BinarySearch
```

Expected output

```text
4
[1, 3]
4
```
