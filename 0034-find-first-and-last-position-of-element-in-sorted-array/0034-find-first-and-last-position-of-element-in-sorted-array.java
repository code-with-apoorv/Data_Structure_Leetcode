class Solution {
    public int[] searchRange(int[] nums, int target) {
         int first = firstPosition(nums,target);
         int last = lastPosition(nums,target);
         return new int[]{first,last};
    }
    public int firstPosition(int [] nums, int target){
        int start = 0;
        int end = nums.length-1;
        int first = -1;
        while(start <= end){
            int mid = start + (end-start)/2;
            if(nums[mid] == target){
                first = mid;
                end = mid - 1;;
            }
            else if(nums[mid] < target){
                start = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        return first;
    }
    public int lastPosition(int[] nums, int target){
        int last = -1;
        int start = 0;
        int end = nums.length-1;
        while(start <= end){
            int mid = start + (end-start)/2;
            if(nums[mid] == target){
                last = mid;
                start = mid + 1;
            }
            else if(nums[mid] < target){
                start = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        return last;
    }
}