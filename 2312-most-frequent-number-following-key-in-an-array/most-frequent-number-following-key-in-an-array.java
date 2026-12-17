class Solution {
    public int mostFrequent(int[] nums, int key) {
        int max=0;
        int ele=0;
        int freq[]=new int[1001];
        for(int i=1;i<nums.length;i++){
             if(nums[i-1]==key){
                freq[nums[i]]+=1;
                if(freq[nums[i]]>max){
                    max=Math.max(max,freq[nums[i]]);
                    ele=nums[i];
                }
             }
        }
        return ele;
    }
}