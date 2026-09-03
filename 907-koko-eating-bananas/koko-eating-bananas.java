class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int low=1;
        int high=Arrays.stream(piles).max().getAsInt();
        int ans=Integer.MAX_VALUE;
        while(low<=high){
            int mid = low+(high-low)/2;
            long time = hours(piles,mid);
            if(time<=h){
                high=mid-1;
                ans=mid;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
    public long hours(int[] piles,int k){
        long totalhours=0;
        for(int pile:piles){
            totalhours += (pile + k - 1) / k;
        }
        return totalhours;
    }
}