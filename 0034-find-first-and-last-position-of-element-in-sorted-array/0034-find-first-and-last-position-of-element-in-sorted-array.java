class Solution {
    public int[] searchRange(int[] arr, int x) {
        int lo = 0;
        int hi = arr.length-1;
    int idx = -1;
    int udx = -1;
    while(lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      if (arr[mid] < x) {
        lo = mid + 1;
      } else if (arr[mid] > x) {
        hi = mid - 1;
      } else {
        idx = mid;
        hi = mid -1;
      }
    }
    lo = 0;
       hi = arr.length - 1;
     while(lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      if (arr[mid] < x) {
        lo = mid + 1;
      } else if (arr[mid] > x) {
        hi = mid - 1;
      } else {
        udx=mid;
        lo = mid+1;
      }
    }
    
    return new int[]{idx,udx};
  }
}