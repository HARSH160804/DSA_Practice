class Solution {
    public int lengthOfLongestSubstring(String s) {
        int low=0;
        int high=0;
        int maxlen=0;

        HashSet<Character> set = new HashSet<>();

        while(high<s.length())
        {
            char ch = s.charAt(high);

            while(set.contains(ch))
            {
                set.remove(s.charAt(low));
                low++;
            }

            set.add(ch);

            maxlen=Math.max(maxlen,(high-low)+1);
            high++;
        }
        
        return maxlen;
    }
}