class Solution {
    public int removeElement(int[] nums, int val) {
        int n = nums.length;
        int[] newArr = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
    if (nums[i] != val) {
        newArr[j] = nums[i];
        j++;
    }
}
 for (int i = 0; i < j; i++) {
            nums[i] = newArr[i];
        }
return j;
    }

  
}