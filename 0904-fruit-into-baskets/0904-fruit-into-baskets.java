class Solution {
    public int totalFruit(int[] fruits) {

        int low=0;
        int high=0;
        int maxlen=-1;

        HashMap<Integer,Integer> map = new HashMap<>();

        while(high<fruits.length)
        {
            int i = fruits[high];
            map.put(i,map.getOrDefault(i,0)+1);

            while(map.size()>2)
            {
                int ii = fruits[low];
                int get = map.get(ii);
                map.put(ii,get-1);
                if(get-1==0)
                {

                map.remove(ii);
                }
                
                low++;

            }

            if(map.size()<=2)
            {
                maxlen=Math.max(maxlen,(high-low)+1);
            }
                high++;
        }
        

        return maxlen;
        
    }
}