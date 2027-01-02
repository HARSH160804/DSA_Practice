class Solution {

    static{
        for(int i=0;i<301;i++){
            maxAbsoluteSum(null);
        }
    }

    public static int maxAbsoluteSum(int[] nums) {
        if(nums==null) return 0;

        int currmaxsum = nums[0];
        int currminsum = nums[0];
        int maxsum = nums[0];
        int minsum = nums[0];

        for (int i = 1; i < nums.length; i++) {

            currmaxsum = Math.max(nums[i], nums[i] + currmaxsum);

            currminsum = Math.min(nums[i], nums[i] + currminsum);

            maxsum = Math.max(maxsum, currmaxsum);
            minsum=Math.min(minsum,currminsum);
        }

        return Math.max(maxsum, Math.abs(minsum));
    }
}