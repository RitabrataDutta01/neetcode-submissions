class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int a=-1, b=-1;
        for(int i=0; i<nums.length; i++){
            int diff = target-nums[i];
            if(map.containsKey(diff)){
                a = map.get(diff);
                b = i;
                return new int[]{a,b};
            }
            else {
                map.put(nums[i], i);
            }
        }
        return new int[]{a,b};
    }
}
