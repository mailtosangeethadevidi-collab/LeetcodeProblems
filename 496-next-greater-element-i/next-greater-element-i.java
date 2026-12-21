class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int nextGreaterSet[]=new int[10001];
        Arrays.fill(nextGreaterSet,-1);
        Stack<Integer> s = new Stack<>();
        for(int i=0;i<nums2.length;i++){
            while(!s.isEmpty() && nums2[i]>nums2[s.peek()]){
                int index=s.pop();
                nextGreaterSet[nums2[index]]=nums2[i];
            }
            s.push(i);
        }
        for(int i=0;i<nums1.length;i++){
            nums1[i]=nextGreaterSet[nums1[i]];
        }

        return nums1;
        
           
    }
}