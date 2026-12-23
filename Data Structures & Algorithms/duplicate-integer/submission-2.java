class Solution {
    public boolean hasDuplicate(int[] nums) {
       Set<Integer> hd = new HashSet<>();
       for (int x : nums){
        if (hd.contains(x)){
            return true;
        }
        hd.add(x);
       }
       return false;
    }
}