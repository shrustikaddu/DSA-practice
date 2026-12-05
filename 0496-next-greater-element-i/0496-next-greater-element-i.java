class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[] ans= new int[m];
        for(int i=0;i<m;i++){
            int nge =-1;
            boolean found =false;
            for(int j=0;j<n;j++){
                if(nums2[j] == nums1[i]){
                    found =true;

                }
                else if(found && nums2[j]>nums1[i]){
                    nge = nums2[j];
                    break;



                }
             
                
            }
               ans[i] = nge;


        } 
        return ans;
    
        
        
    }
}