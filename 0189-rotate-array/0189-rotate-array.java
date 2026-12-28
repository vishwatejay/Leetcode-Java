class Solution {
    public void rotate(int[] nums, int k) { 
        int n=nums.length;
        k = k%n;
        if(k!=0){
        int l=0;
        int r=n-1; 
        for(int i=0;i<n/2 && l<r; i++){
            int temp1 = nums[l];
            nums[l] = nums[r];
            nums[r] = temp1;
            l++; r--;
        }
        l=0; r=k-1;
        for(int i=0;i<k/2 && l<r; i++){
            int temp2 = nums[l];
            nums[l] = nums[r];
            nums[r] = temp2;
            l++; r--;
        }
        l=k; r=n-1;
        for(int i=0;i<(n-k)/2 && l<r; i++){
            int temp3 = nums[l];
            nums[l] = nums[r];
            nums[r] = temp3;
            l++; r--;
        }
        }
    }
}