class Solution {
    public boolean divideArray(int[] nums) {
        HashMap<Integer,Integer> hm= new HashMap<>();
        for(int ele:nums){
            hm.put(ele,hm.getOrDefault(ele,0)+1);
        }
        int count=0;
        for(int value:hm.values()){
            System.out.println(value);
            if(value%2==0)
              count+=value/2;
              if(count>=nums.length/2)
                return true;
        }
       return false; 
    }
}