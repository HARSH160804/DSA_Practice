class Solution {
    public int minSubArrayLen(int target, int[] nums) {
         
         int low=0;
         int high=0;
         int sum =0;
         int min_len = Integer.MAX_VALUE;

        while(high<nums.length)
        {
            sum=sum+nums[high];

            while(sum>=target && low<nums.length)
            {
                min_len = Math.min(min_len,(high-low)+1);
                sum = sum-nums[low];
                low++;
                
                
            }

            high++;

        }

        
        if(min_len == Integer.MAX_VALUE)
        {
            return 0;
        }
        else return min_len;





    }
}