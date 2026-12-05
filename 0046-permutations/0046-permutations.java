class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        // int[] nums = new int[3];
        permutation(nums,ans, new ArrayList<>());
        return ans;
    }
    public void permutation(int[] nums, List<List<Integer>> ans, List<Integer> list) {
        if(list.size()==nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int num: nums) {
            if(list.contains(num)) {
                continue;
            }
            list.add(num);
            permutation(nums,ans,list);
            list.remove(list.size()-1);
        }
    }
    public static void main(String args[]) {
        int[] nums = {1,2,3};

    }
}