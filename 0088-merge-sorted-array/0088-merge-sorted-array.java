class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] nums3 = new int[m+n];
        System.out.println(nums3.length);
        int i=0, j=0, k = 0;
        if(n != 0) {
            while (i < m && j < n) {
                if (nums1[i] <= nums2[j] ) {
                    nums3[k] = nums1[i];
                    i++; 
                    System.out.println(nums3[k]);
                } else {
                    nums3[k] = nums2[j];
                    j++; 
                    System.out.println(nums3[k]);
                }
                k++;
                
            }
            while(i<m){
                nums3[k] = nums1[i];
                System.out.println(nums3[k]);
                i++; k++;
            }
            while(j<n){
                nums3[k] = nums2[j];
                System.out.println(nums3[k]);
                j++; k++;
            }
            System.arraycopy(nums3, 0 , nums1, 0, nums1.length);
        }
    }
}