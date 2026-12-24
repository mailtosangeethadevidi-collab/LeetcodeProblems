class Solution {
    public int removeElement(int[] nums, int val) {
        int l=0;
        int r=nums.length-1;
        while(l<=r){
            if(nums[l]==val && nums[r]!=val){
                int temp=nums[l];
                nums[l]=nums[r];
                nums[r]=temp;
                l++;
                r--;
            }
            if(nums[l]!=val){
              l++;
            }
            if(nums[r]==val){
                r--;
            }
            // System.out.println("l="+l+"-----"+" r="+r+"------nums[l]="+nums[l]+"------nums[r]="+nums[r]);

               
        }
        //  System.out.println(Arrays.toString(nums));
        return r+1;
    }
}