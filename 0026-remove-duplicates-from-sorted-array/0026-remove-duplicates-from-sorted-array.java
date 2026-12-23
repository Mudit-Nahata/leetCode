class Solution {
    public int removeDuplicates(int[] nums) {

        int lastNumber = nums[0];

        int index = 1;

        for(int i : nums){

            if(i != lastNumber){
              nums[index] = i;
              lastNumber = i;
              index++;
            }
        }

        return index;
    
    }
}