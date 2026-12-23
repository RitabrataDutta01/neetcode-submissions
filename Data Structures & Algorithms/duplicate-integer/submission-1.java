
class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num: nums){
            int pres = map.getOrDefault(num, 0);
            if (pres>0){
                return true;
            } else {
                map.put(num, 1);
            }
        }
        return false;
    }
}