class Solution {
    public int findDuplicate(int[] nums) {
        
        int low=nums[0];
        int high=nums[0];

        while(true)
        {
            low=nums[low];
            high=nums[nums[high]];

            if(low==high)
            {
                break;
            }
        }

        low=nums[0];
        while(high!=low)
        {
            low=nums[low];
            high=nums[high];
        }
        
        return low;

    }
}