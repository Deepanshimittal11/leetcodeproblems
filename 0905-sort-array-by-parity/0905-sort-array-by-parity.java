class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int[] ans = new int[nums.length];
        int ind = 0;
        int n = nums.length;
        int odd = n-1;
        for(int i=0;i<n;i++){
            if(nums[i]%2==0){
                ans[ind++] = nums[i];
            }
            else{
                ans[odd--] = nums[i];
            }
        }
        return ans;
    }
}