class Solution {
    public long maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;
        int second_max = Integer.MIN_VALUE;

        for(int i=0; i< nums.length; i++)
        {
            if(Math.abs(nums[i]) > max)
            {
                second_max = max;
                max = Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i]) > second_max)
            {
                second_max = Math.abs(nums[i]);
            }
        }
        return (long) max * second_max * 100000;        
    }
}