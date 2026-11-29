class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<Integer> set = new HashSet<>();
        List<List<Integer>> result = new ArrayList<>();
        set.add(nums[0]);

        for(int i=1; i<nums.length; i++){
            for(int j=i+1; j<nums.length; j++){
                if(set.contains(-1*(nums[i]+nums[j]))){
                    List<Integer> temp = new ArrayList<>();

                    temp.add(-1*(nums[i]+nums[j]));
                    temp.add(nums[i]);
                    temp.add(nums[j]);

                    Collections.sort(temp);

                    if(!result.contains(temp)){
                        result.add(new ArrayList<>(temp));
                    }
                }
            }
            set.add(nums[i]);
        } 

        return result;
    }
}
