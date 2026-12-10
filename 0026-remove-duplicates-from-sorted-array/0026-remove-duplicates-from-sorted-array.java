class Solution {
    public int removeDuplicates(int[] nums) {
        int i = 0;
        int j = 1;
        while ( j < nums.length) {
            if (nums.length == 0){
                return 0;
            }
            if (nums[j] != nums[i]){
            i++;
            nums[i] = nums[j];//this means copy the value of index j into the index i position
            }
            j++;
            }
            return i + 1;
        }
    }