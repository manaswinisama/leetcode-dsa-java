/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=0,r=n;
        int mid;
        while(l<=r){
            mid=l+(r-l)/2;
            boolean a=isBadVersion(mid);
            if(a){
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return l;
    }
}