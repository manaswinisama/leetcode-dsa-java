class Solution {
    public int atmost(int[] nums, int k) {
        int l=0,ans=0,temp=0;
        for(int r=0;r<nums.length;r++){
            if(nums[r]%2!=0){
                temp+=1;
            }
            while(temp>k){
                if(nums[l]%2!=0){
                    temp-=1;
                }
                l++;
            }
            if(temp<=k){
                ans+=r-l+1;
            }
        }
        return ans;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        return atmost(nums,k)-atmost(nums,k-1);
    }
}