class Solution {
    public boolean checkIfExist(int[] arr) {
       HashSet<Integer>Set=new HashSet<>();
        for(int num:arr){
            if(Set.contains(2*num) || (num%2==0 && Set.contains(num/2))){
                return true;
            }
            Set.add(num);
        }
        return false;
    }
}