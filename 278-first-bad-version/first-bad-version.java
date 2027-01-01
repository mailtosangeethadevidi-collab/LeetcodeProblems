/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=1;
        int r=n;
        while(l<=r){
          int mid=l+(r-l)/2;
          boolean isbad=isBadVersion(mid);
          if(!isbad)
            l=mid+1;
          else if(isbad && mid>1 &&!isBadVersion(mid-1) ){
            return mid;
          }
          else
           r=mid-1;

        }
    return 1;
    }
}