import java.util.Arrays;
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int [] merged=new int[m+n];
        int cnt=0,i;
        for(i=0;i<m;i++){
            merged[i]=nums1[i];
            cnt++;
        }
        for(i=0;i<n;i++){
            merged[cnt]=nums2[i];
            cnt++;
        }
        Arrays.sort(merged);

        for (int j = 0; j < m + n; j++) {
            nums1[j] = merged[j];
        }
    }
}