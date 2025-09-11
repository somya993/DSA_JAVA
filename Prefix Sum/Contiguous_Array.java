/*Given a binary array nums, return the maximum length of a contiguous subarray with an equal number of 0 and 1.
Input: nums = [0,1,1,1,1,1,0,0,0]
Output: 6
Explanation: [1,1,1,0,0,0] is the longest contiguous subarray with equal number of 0 and 1.

Input: nums = [0,1,0]
Output: 2
Explanation: [0, 1] (or [1, 0]) is a longest contiguous subarray with equal number of 0 and 1.
*/

class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n + 1];

        // Step 1: Build prefix sum (0 → -1, 1 → +1)
        for (int i = 0; i < n; i++) {
            int val = (nums[i] == 1) ? 1 : -1;
            prefix[i + 1] = prefix[i] + val;
        }

        // Step 2: Store first occurrence of each prefix sum
        Map<Integer, Integer> firstIndex = new HashMap<>();
        int maxLen = 0;
        
        for (int i = 0; i <= n; i++) {
            if (firstIndex.containsKey(prefix[i])) {
                maxLen = Math.max(maxLen, i - firstIndex.get(prefix[i]));
            } else {
                firstIndex.put(prefix[i], i);
            }
        }

        return maxLen;
    }
}


/*
| i | nums\[i] | val (=1 or -1) | prefix\[i+1]  |
| - | -------- | -------------- | ------------- |
| 0 | 0        | -1             | 0 + (-1) = -1 |
| 1 | 1        | +1             | -1 + 1 = 0    |
| 2 | 1        | +1             | 0 + 1 = 1     |
| 3 | 1        | +1             | 1 + 1 = 2     |
| 4 | 1        | +1             | 2 + 1 = 3     |
| 5 | 1        | +1             | 3 + 1 = 4     |
| 6 | 0        | -1             | 4 + (-1) = 3  |
| 7 | 0        | -1             | 3 + (-1) = 2  |
| 8 | 0        | -1             | 2 + (-1) = 1  |

prefix = [0, -1, 0, 1, 2, 3, 4, 3, 2, 1]
 index   0   1  2  3  4  5  6  7  8  9

i = 0 → prefix[0] = 0
Not in map → store 0 → 0
Map = {0=0}

i = 1 → prefix[1] = -1
Not in map → store -1 → 1
Map = {0=0, -1=1}

i = 2 → prefix[2] = 0
Already in map at index 0
Subarray length = 2 - 0 = 2
maxLen = 2

i = 3 → prefix[3] = 1
Not in map → store 1 → 3
Map = {0=0, -1=1, 1=3}

i = 4 → prefix[4] = 2
Not in map → store 2 → 4
Map = {0=0, -1=1, 1=3, 2=4}

i = 5 → prefix[5] = 3
Not in map → store 3 → 5
Map = {0=0, -1=1, 1=3, 2=4, 3=5}

i = 6 → prefix[6] = 4
Not in map → store 4 → 6
Map = {0=0, -1=1, 1=3, 2=4, 3=5, 4=6}

i = 7 → prefix[7] = 3
Already in map at index 5
Subarray length = 7 - 5 = 2
maxLen = 2 (unchanged)

i = 8 → prefix[8] = 2
Already in map at index 4
Subarray length = 8 - 4 = 4
maxLen = 4

i = 9 → prefix[9] = 1
Already in map at index 3
Subarray length = 9 - 3 = 6

maxLen = 6 ✅
*/
/*
how we will gwt idea that in this problem prefix sum approach will be used?
You should consider prefix sums when:
Problem involves subarrays (continuous ranges).
You need to compute sums or balances of elements.
You’re asked to check for conditions like:
equal counts (0s & 1s, positives & negatives, evens & odds).
specific sum (find subarray with sum = k, or longest/shortest subarray with some property).
*/
/*
maxLen = Math.max(maxLen, i - firstIndex.get(prefix[i])); how to get idea of this line?
