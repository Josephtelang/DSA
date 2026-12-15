class Solution {
    public static void heapify(int nums[],int i, int size){
        int leftIdx = 2*i+1;
        int rightIdx = 2*i+2;
        int maxIdx = i;

        if(leftIdx < size && nums[maxIdx] < nums[leftIdx]){
            maxIdx = leftIdx;
        }

        if(rightIdx < size && nums[maxIdx] < nums[rightIdx]){
            maxIdx = rightIdx;
        }

        if(maxIdx != i){
            int temp = nums[i];
            nums[i] = nums[maxIdx];
            nums[maxIdx] = temp;

            heapify(nums,maxIdx,size);
        }
    }
    public void heapSort(int nums[]){
        int n = nums.length;

        for(int i= n/2 -1 ; i>=0 ; i--){
            heapify(nums,i,n);
        }

        for(int i= n-1 ; i>0 ; i--){
            int temp = nums[0];
            nums[0] = nums[i];
            nums[i] = temp;

            heapify(nums,0,i);
        }
    }
    public int[] sortArray(int[] nums) {
        heapSort(nums);
        return nums;
    }
}