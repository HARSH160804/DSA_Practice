class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int minlen = Integer.MAX_VALUE;
        int low=0;
        int high=0;
        int sum=0;


        while(high<nums.length)
        {
            sum = sum+nums[high];

            while(sum>=target)
            {
                minlen=Math.min(minlen,high-low+1);
                sum = sum-nums[low];
                low++;
            }



            high++;

        }
        

       return  minlen == Integer.MAX_VALUE? 0 : minlen;


        

        
    }
}