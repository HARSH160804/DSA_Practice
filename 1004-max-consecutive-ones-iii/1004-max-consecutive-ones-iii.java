class Solution {
    public int longestOnes(int[] nums, int k) {
        int low=0;
        int high=0;
        int zeroflip=0;
        int maxlen=0;

        while(high<nums.length)
        {
            if(nums[high]==0)
            {
                zeroflip++;
            }

            while(zeroflip>k)
            {
                if(nums[low]==0)
                {
                    zeroflip--;
                    low++;
                }
                else 
                low++;
            }

            maxlen = Math.max(maxlen,high-low+1);
            high++;
        }

        return maxlen;
        
    }
}