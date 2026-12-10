class Solution {
    public int binary(int[] nums,int start , int end, int target){
        if (start > end) {
            return -1;
        }
        int mid = start + (end - start) / 2;
        if(target==nums[mid]){
            return mid;
        }
        else if(target > nums[mid]){
            return binary(nums,mid+1,end,target);
        }
        else {
            return binary(nums,start,mid-1,target);
        }

    }
    public int search(int[] nums, int target) {
        
        int start=0;
        int end=(nums.length)-1;
        int index=binary(nums,start,end,target);
        return index;
    }
}
