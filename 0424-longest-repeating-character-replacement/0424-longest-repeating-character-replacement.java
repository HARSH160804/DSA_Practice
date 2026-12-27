class Solution {
    public int characterReplacement(String s, int k) {
        
        int low=0;
        int high=0;
        int maxlen=-1;
        int maxfreq=0;

        HashMap<Character,Integer> map = new HashMap<>();

        while(high<s.length())
        {
            // add character
            char ch =s.charAt(high);
            map.put(ch,map.getOrDefault(ch,0)+1);
            maxfreq = Collections.max(map.values()); //max value of hashmap

            
            // remove elemt from left
            while((high-low+1)-maxfreq > k)
            {
                char c =s.charAt(low);
                map.put(c,map.get(c)-1);
                if(map.get(c) == 0)
                {
                    map.remove(c);
                }
                low++;
                maxfreq = map.isEmpty() ? 0 : Collections.max(map.values());
                
            }





            maxlen=Math.max(maxlen,(high-low)+1);
            high++;
        }
        return maxlen;
        
    }
}