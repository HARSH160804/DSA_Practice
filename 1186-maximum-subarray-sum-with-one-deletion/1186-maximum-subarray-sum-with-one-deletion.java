class Solution {
    public int maximumSum(int[] arr) {

        int onedel=arr[0];
        int nodel=arr[0];
        int result=arr[0];

        for(int i=1;i<arr.length;i++)
        {
            // kya hum onedel mai previous onedel add karei ya nodel bada hai
            onedel= Math.max(onedel+arr[i],nodel);

            //vanilla kadane

            nodel=Math.max(arr[i],nodel+arr[i]);

            //result obvio

            result=Math.max(result,Math.max(onedel,nodel));
        }
        return result;
        
    }
}