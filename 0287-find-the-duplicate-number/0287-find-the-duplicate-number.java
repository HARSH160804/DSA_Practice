class Solution {
    public int findDuplicate(int[] nums) {

        HashSet<Integer> set = new HashSet<>();
        int high=0;

        while(high<nums.length)
        {
            if(set.contains(nums[high]))
            {
                return nums[high];
            }
            set.add(nums[high]);
            high++;

        
        }
        return 0;
        
    }
}