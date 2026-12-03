class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] arr = new int[nums1.length];
        int k = 0;
        for(int i = 0; i < nums1.length; i++) {
            int s = 0;
            for(int j = 0; j < nums2.length; j++) {
                if(nums1[i] == nums2[j]) {
                    for(int h = j + 1; h < nums2.length; h++) {
                        if(nums2[h] > nums1[i]) {
                            s++;
                            arr[k++] = nums2[h];
                            break;
                        }
                    }
                    break;
                }
            }
            if(s == 0) {
                arr[k++] = -1;
            }
        }
        return arr;
    }
}