class Solution {
    public int maximumSum(int[] arr) {

        int keep=arr[0];
        int delete=0;
        int result=arr[0];

        for(int i=1;i<arr.length;i++)
        {
            int oldkeep = keep;

            // we are making 2 states one is keep another 
            //is delete and in keep we are check is this soln better or adding previous one is 

            //for delete we are checking is adding this element to the deleted array better say we delete -2 so we have 1 as a solution in deleted array so should we add 0 liek 1,0 or the keep is better why we are taking previosi keep cuz we want to compare at same level and since keep changed before delete thats why 

            // No deletion
            keep = Math.max(arr[i],keep+arr[i]);

            //atmost one deletion

            delete=Math.max(delete+arr[i],oldkeep);

            result=Math.max(result,Math.max(keep,delete));
        }
        return result;
        
    }
}