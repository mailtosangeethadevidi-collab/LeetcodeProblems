class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
       if(nums[0]>=0 && nums[1]>=0){
          return (long)nums[n-1]*nums[n-2]*100000;
       }
       else if(nums[0]<0&&nums[1]<0&&nums[n-1]<=0)
         return (long)nums[0]*nums[1]*100000;

       else if(nums[0]<0&&nums[n-1]>0){
        // System.out.println("ye00");
          return Math.max(100000L*nums[n-1]*nums[n-2],Math.max((long)nums[0]*-100000L*nums[n-1],100000L*nums[0]*nums[1]));
          
       }
       return 0; 

    }
}