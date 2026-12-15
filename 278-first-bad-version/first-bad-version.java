/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left=1;
        int right = n;
        while(left<right){
            int mid = left + (right-left)/2;
            if(isBadVersion(mid)==true && mid>0 && isBadVersion(mid-1)==false)
            return mid;
            if(isBadVersion(mid)==true)
            right = mid;
            if(isBadVersion(mid)==false)
            left = mid +1;
        }
        return left;
    }
}