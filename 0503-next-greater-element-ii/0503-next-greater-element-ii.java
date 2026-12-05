class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        for(int i =0;i<n;i++){
            int nge =-1;
            boolean found = false;
            for(int j=1;j<n;j++ ){
                int index = (i+j) % n;
                if(nums[index]>nums[i]){
                    nge = nums[index];
                    break;
                }
            }
            ans[i]=nge;
        

        }
        return ans;
        
    }
}
