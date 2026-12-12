class Solution {
    public long maxProduct(int[] nums) {
    
        long res=0;
        for(int i=0;i<nums.length;i++){
            nums[i]=Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        int one=nums[nums.length-1];
        int two=nums[nums.length-2];
        return (long)one*two*100000;
        
    }
}