class Solution {
    public int longestValidSubarray(int[] nums) {
        ArrayList<Long> prefix=new ArrayList<>();
        
 
        
        int max=0;
        for(int i=0;i<nums.length;i++){
            long sum=0;
           HashMap<Long,Integer> map = new HashMap<>();
            for(int j=i;j<nums.length;j++){
                 sum+=nums[j];
                map.put((long)nums[j],1);
              
               
                long len=j-i+1;
                if(sum%(len)==0 && !map.containsKey(sum/(len))){
                    max=Math.max(max,j-i+1);
                }
                  
                
            }
        }
        return max;
        
    }
}