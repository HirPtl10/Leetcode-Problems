class Solution {
    long sumMax(int[] nums) {
        long contri = 0;
        Stack<Integer> s = new Stack<>();
        int n = nums.length;

        for(int i = 0; i <= n; i++) {
            while(!s.isEmpty() && (i == n || nums[s.peek()] <= nums[i])) {
                int mid = s.pop();
                int left = (s.isEmpty() ? -1 : s.peek());
                int right = i;

                long diff = (long) (mid - left) * (right - mid);
                contri += diff * nums[mid];
            }
            if(i < n) {
                s.push(i);
            }
        }
        
        return contri;
    }

    long sumMin(int[] nums) {
        long contri = 0;
        Stack<Integer> s = new Stack<>();
        int n = nums.length;

        for(int i = 0; i <= n; i++) {
            while(!s.isEmpty() && (i == n || nums[s.peek()] >= nums[i])) {
                int mid = s.pop();
                int left = (s.isEmpty() ? -1 : s.peek());
                int right = i;

                long diff = (long) (mid - left) * (right - mid);
                contri += diff * nums[mid];
            }
            if(i < n) {
                s.push(i);
            }
        }

        return contri;
    }

    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }
}