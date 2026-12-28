class Solution {

    public int sum(int n)
    {
        int sum=0;

        while(n>0)
        {
            int d = n%10;
            sum = sum + (d*d);
            n=n/10;
        }

        return sum;
    }


    public boolean isHappy(int n) {

        HashSet <Integer> set = new HashSet<>();

        while(n!=1)
        {
            if(set.contains(n))
            {
                return false;
            }
            
            set.add(n);
            n=sum(n);
        }

        return true;

        

        
    }
}