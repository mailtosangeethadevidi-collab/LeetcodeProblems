class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        int hash1[]=new int[101];
        int hash2[]=new int[101];
        int hash3[]=new int[101];
        boolean b[]=new boolean[101];
        for(int ele : nums1){
            hash1[ele]++;
        }
        for(int ele:nums2){
           
            hash2[ele]++;
        }
        for(int ele:nums3){
           
            hash3[ele]++;
        }
        List<Integer> l = new ArrayList<>();
        for(int ele:nums1){
          if(!b[ele]&&((hash1[ele]>=1&&hash2[ele]>=1) || (hash2[ele]>=1&&hash3[ele]>=1) ||(hash1[ele]>=1&&hash3[ele]>=1))){
            b[ele]=true;

            l.add(ele);
          }
        }
        for(int ele:nums2){
          if(!b[ele]&&((hash1[ele]>=1&&hash2[ele]>=1) || (hash2[ele]>=1&&hash3[ele]>=1) ||(hash1[ele]>=1&&hash3[ele]>=1))){
            b[ele]=true;

            l.add(ele);
          }
        }
        for(int ele:nums3){
         if(!b[ele]&&((hash1[ele]>=1&&hash2[ele]>=1) || (hash2[ele]>=1&&hash3[ele]>=1) ||(hash1[ele]>=1&&hash3[ele]>=1))){
            b[ele]=true;

            l.add(ele);
          }
        }
        return l;
    }
}