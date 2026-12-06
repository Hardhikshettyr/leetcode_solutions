class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>Set=new HashSet<>();
        for(int num:nums){
            Set.add(num);
        }
        int max=0;
        for(int num:Set){
            if(!Set.contains(num-1)){
                int count=1;
                int current=num;

                while(Set.contains(current+1)){
                    count++;
                    current++;
                }

                max=Math.max(max,count);
            }
        }
        return max;
    }
}