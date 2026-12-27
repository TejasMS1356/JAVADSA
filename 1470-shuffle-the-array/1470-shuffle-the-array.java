class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] arr1=new int[n];
        int[] arr2=new int[n];
        int[] ans=new int[2*n];
        int k=0;
        int j=0;
        int h=0;
        for(int i=0;i<n;i++){
            arr1[i]=nums[i];
        }
        for(int i=n;i<2*n;i++){
            arr2[h]=nums[i];
            h++;
        }
        for(int i=0;i<n;i++){
            ans[k]=arr1[j];
            k++;
            ans[k]=arr2[j];
            k++;
            j++;

        }


        return ans;
    }
}