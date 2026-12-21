class Solution {
    public void moveZeroes(int[] nums) {
        if (nums.length == 1){
            return;
        }
        int l = 0;
        int r = 1;
        while (r < nums.length){
            if (nums[l] != 0){
                l++;
                r++;
                continue;
            }
            if (nums[r] == 0){
                r++;
                continue;
            }
            int inR = nums[r];
            nums[r] = nums[l];
            nums[l] = inR;
            l++;
            r++;
        }
    }
}