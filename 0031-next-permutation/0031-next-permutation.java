class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int i = n - 1;
        while(i > 0 && nums[i] <= nums[i-1]) {
            i--;
        }

        if(i == 0) {
            Arrays.sort(nums);
            return;
        }

        int j = n - 1;

        while (j >= i && nums[j] <= nums[i - 1]) {
            j--;
        }

        swap(nums, i-1, j);
        reverse(nums, i, n - 1);
    }

    void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    void reverse(int[] nums, int left, int right) {
        while(left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
}