class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int a=-1, b=-1;
        for(int i=0; i<nums.length; i++){
            int diff = target-nums[i];
            int pres = map.getOrDefault(diff,0);
            if(pres > 0){
                a = pres-1;
                b = i;
                break;
            } else {
                map.put(nums[i], i+1);
            }
        }
        return new int[]{a,b};
    }
}
