class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low=1;
        
        int max = piles[0];

for (int i = 1; i < piles.length; i++) {
    max = Math.max(max, piles[i]);
}
        int high=max;
            int ans=Integer.MAX_VALUE;
        while(low<=high){
            int mid=low+(high-low)/2;
            int total=0;
            for(int i=0;i<piles.length;i++){
                total += Math.ceil((double) piles[i] / mid);
            }
            if(total<=h){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
}