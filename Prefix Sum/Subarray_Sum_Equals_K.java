/*
Given an array of integers nums and an integer k, return the total number of subarrays whose sum equals to k.
Input: nums = [1,2,3], k = 3
Output: 2
*/

class Solution {
    public int subarraySum(int[] nums, int k) {
        int curr=0; 
        int res=0;
        Map<Integer,Integer> map=new HashMap();
        map.put(0,1); //means 0 came 1 time in map
        for(int i:nums){
            curr+=i; //curr here acts as prefix sum
            res+=map.getOrDefault(curr-k,0);
            map.put(curr,map.getOrDefault(curr,0)+1);
        }
        return res;
    }
}

explanation in notes