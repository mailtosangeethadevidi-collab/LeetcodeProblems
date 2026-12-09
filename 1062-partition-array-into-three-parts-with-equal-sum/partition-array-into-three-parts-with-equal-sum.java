class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
       
        long totalsum = 0;
        for (int ele : arr) {
            totalsum += ele;
        }
        if(totalsum%3!=0)
          return false;

        long partSum=totalsum/3;
        int partsCount=0;

        long currSum=0;

        for(int ele:arr){
            currSum+=ele;
            if(currSum==partSum){
                currSum=0;
                partsCount++;
            }
            if(partsCount==3)
              return true;
        }

        return false;
    }
}