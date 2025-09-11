/*Input
["NumArray", "sumRange", "sumRange", "sumRange"]
[[[-2, 0, 3, -5, 2, -1]], [0, 2], [2, 5], [0, 5]]
Output
[null, 1, -1, -3]

Explanation
NumArray numArray = new NumArray([-2, 0, 3, -5, 2, -1]);
numArray.sumRange(0, 2); // return (-2) + 0 + 3 = 1
numArray.sumRange(2, 5); // return 3 + (-5) + 2 + (-1) = -1
numArray.sumRange(0, 5); // return (-2) + 0 + 3 + (-5) + 2 + (-1) = -3
*/


class NumArray {
    private int[] prefixsum;
    public NumArray(int[] nums) {
        prefixsum=new int[nums.length+1];
        prefixsum[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            prefixsum[i]=prefixsum[i-1]+nums[i];
        }
    }
    
    public int sumRange(int left, int right) {
        if (left == 0) {
            return prefixsum[right];
        }
        return (prefixsum[right]-prefixsum[left-1]);
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */


/*why first element is null in this solution?

NumArray obj = new NumArray(nums);  // constructor → no return value
System.out.println(obj.sumRange(0, 2));  // prints 1
When LeetCode evaluates, it still has to give an "output array" corresponding to each input operation.
So for the constructor → null
For function calls → actual results.
*/