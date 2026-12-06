class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer>Map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if((Map.containsKey(nums[i])) && Math.abs((Map.get(nums[i]))-i)<=k){
                return true;
            }
            Map.put(nums[i],i);
        }
        return false;
    }
}