class Solution {
    public int[] sortedSquares(int[] nums) {
        int low=0;
        int high = nums.length-1;
        int k = nums.length-1;
        int[] result = new int[nums.length];

        while(low<=high)
        {
            int v1= (int)Math.pow(nums[low],2);
            int v2=(int)Math.pow(nums[high],2);

            if(v1<=v2)
            {
                result[k]=v2;
                high--;
                k--;
            }
            else if(v1>v2)
            {
               result[k]=v1;
                low++;
                k--;
            }
            
        }
        return result;

        
    }
}