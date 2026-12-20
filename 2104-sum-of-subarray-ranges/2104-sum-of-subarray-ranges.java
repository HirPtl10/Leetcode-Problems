class Solution {
    public long subArrayRanges(int[] nums) {
        int min = 0;
        int max = 0;
        long sum = 0;

        for(int i = 0; i < nums.length; i++) {
            min = nums[i];
            max = nums[i];
            for(int j = i; j < nums.length; j++) {
                if(nums[j] < min) {
                    min = nums[j];
                } else if(nums[j] > max) {
                    max = nums[j];
                }

               int diff = max - min;
               sum += (long) diff;
            }
        }

        return sum;
    }
}