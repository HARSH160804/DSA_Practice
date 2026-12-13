class Solution {
    public int removeDuplicates(int[] nums) {
        int slow=0;
        int fast=1;
        int c=1;

        while(fast<nums.length)
        {
            if(nums[slow]==nums[fast])
            {
                fast++;

            }
            else
            {
                int temp= nums[slow+1];
                nums[slow+1] = nums[fast];
                nums[fast]=temp;
                slow++;
                fast++;
                c++;
            }
        }

        return c;
    }
}