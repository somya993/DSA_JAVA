# Maximum Product Subarray – Kadane's Algorithm (LeetCode 152)

## 1. Problem

Find the contiguous, non-empty subarray having the maximum product and return that product.

**Example:**
```java
nums = [2, 3, -2, 4]
Output = 6
```

Maximum product subarray = `[2, 3]`

Product = `2 * 3 = 6`

## 2. Approach – Kadane's Algorithm

Unlike Maximum Subarray Sum, here we maintain three variables:

- `currMax`: Maximum product ending at the current index.
- `currMin`: Minimum product ending at the current index.
- `maxProduct`: Overall maximum product found so far.

**Why do we need currMin?**

When we multiply by a negative number:
- Maximum product can become minimum.
- Minimum product can become maximum.

Example: `-6 * -4 = 24`

Therefore, we track both maximum and minimum products.

## 3. Java Code

```java
class Solution {
    public int maxProduct(int[] nums) {

        int currMax = nums[0];
        int currMin = nums[0];
        int maxProduct = nums[0];

        for (int i = 1; i < nums.length; i++) {

            // Swap when current element is negative
            if (nums[i] < 0) {
                int temp = currMax;
                currMax = currMin;
                currMin = temp;
            }

            // Maximum product ending at current index
            currMax = Math.max(nums[i], currMax * nums[i]);

            // Minimum product ending at current index
            currMin = Math.min(nums[i], currMin * nums[i]);

            // Update overall maximum product
            maxProduct = Math.max(maxProduct, currMax);
        }

        return maxProduct;
    }
}
```

## 4. Dry Run

**Input:**
```java
nums = [2, 3, -2, 4]
```

**Initialization:**
```java
currMax = 2;
currMin = 2;
maxProduct = 2;
```

| i | nums[i] | Swap? | currMax | currMin | maxProduct |
|---|---:|---|---:|---:|---:|
| Initial | 2 | No | 2 | 2 | 2 |
| 1 | 3 | No | 6 | 3 | 6 |
| 2 | -2 | Yes | -2 | -12 | 6 |
| 3 | 4 | No | 4 | -48 | 6 |

### Iteration-wise explanation

**i = 1, nums[i] = 3**

```java
currMax = Math.max(3, 2 * 3) = 6;
currMin = Math.min(3, 2 * 3) = 3;
maxProduct = Math.max(2, 6) = 6;
```

**i = 2, nums[i] = -2**

Since the current element is negative, swap `currMax` and `currMin`.

Before swap:
```java
currMax = 6;
currMin = 3;
```

After swap:
```java
currMax = 3;
currMin = 6;
```

Now calculate:
```java
currMax = Math.max(-2, 3 * -2) = -2;
currMin = Math.min(-2, 6 * -2) = -12;
maxProduct = Math.max(6, -2) = 6;
```

**i = 3, nums[i] = 4**

No swapping because 4 is positive.

```java
currMax = Math.max(4, -2 * 4) = 4;
currMin = Math.min(4, -12 * 4) = -48;
maxProduct = Math.max(6, 4) = 6;
```

**Final Output:**
```java
6
```

Maximum product subarray = `[2, 3]`

## 5. Important Logic to Remember

**1. Why swap currMax and currMin?**

A negative number reverses the effect of maximum and minimum products. The previous minimum can become the new maximum.

**2. Why use Math.max(nums[i], currMax * nums[i])?**

Two choices:
- Start a new subarray from the current element.
- Extend the previous subarray.

Choose the larger product.

**3. Why initialize with nums[0] instead of 0?**

To handle arrays containing only negative numbers and ensure the subarray is non-empty.

## 6. Complexity Analysis

- Time Complexity: `O(n)` – Traverse the array once.
- Space Complexity: `O(1)` – Use only three variables.

## 7. Key Difference: Maximum Sum vs Maximum Product

| Maximum Subarray Sum | Maximum Product Subarray |
|---|---|
| Track current sum | Track current maximum and minimum products |
| Negative values reduce sum | Negative values can increase product |
| One running maximum is sufficient | Both maximum and minimum are required |

**Interview takeaway:** Always track both `currMax` and `currMin` in Maximum Product Subarray because multiplying by a negative number can turn the minimum product into the maximum product.

## 4.2 Dry Run – Zero Value

**Input:**
```java
nums = [-2, 0, -1]
```

**Initialization:**
```java
currMax = -2;
currMin = -2;
maxProduct = -2;
```

| i | nums[i] | Swap? | currMax | currMin | maxProduct |
|---|---:|---|---:|---:|---:|
| Initial | -2 | No | -2 | -2 | -2 |
| 1 | 0 | No | 0 | 0 | 0 |
| 2 | -1 | Yes | -1 | -1 | 0 |

### Iteration-wise explanation

**i = 1, nums[i] = 0**

Zero is not negative, so no swapping.

```java
currMax = Math.max(0, -2 * 0) = 0;
currMin = Math.min(0, -2 * 0) = 0;
maxProduct = Math.max(-2, 0) = 0;
```

**i = 2, nums[i] = -1**

Since -1 is negative, swap `currMax` and `currMin`.

Before swap:
```java
currMax = 0;
currMin = 0;
```

After swap:
```java
currMax = 0;
currMin = 0;
```

Now calculate:

```java
currMax = Math.max(-1, 0 * -1) = 0;
currMin = Math.min(-1, 0 * -1) = -1;
maxProduct = Math.max(0, 0) = 0;
```

**Final Output:**
```java
0
```

**Explanation:**
- Zero breaks the previous product sequence.
- The algorithm can start a new subarray from the next element.
- Since the array contains zero, the maximum product is 0.

**Important:** We don't need a separate `if (nums[i] == 0)` condition. The existing `Math.max()` and `Math.min()` logic handles zero automatically.
