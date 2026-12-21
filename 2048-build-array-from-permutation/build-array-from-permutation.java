class Solution {
    public int[] buildArray(int[] nums) {
        int data;
        int dummy[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            data=nums[i];
            dummy[i]=nums[data];
        }
        return dummy;
    }
}