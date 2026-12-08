class Solution {
    public int minimumAverageDifference(int[] nums) {

        long sum=0;
        for(int ele:nums){
            sum+=ele;
        }

        int minindex=0;
        int minvalue=Integer.MAX_VALUE;
        long currsum=0;
        int sec=0;
        for(int i=0;i<nums.length;i++){
             currsum+=nums[i];
             sum-=nums[i];
             int first=(int)(currsum/(i+1));
             if(i<nums.length-1)
              sec=(int)(sum/(nums.length-(i+1)));
              else
                sec=0;
            int diff=Math.abs(first-sec);
            // System.out.println("currsum="+first+"---"+"sum="+sec+"------------diff="+diff);
            if(diff<minvalue){
                minindex=i;
                minvalue=diff;
           }
            

        }
        return minindex;
    }  
}