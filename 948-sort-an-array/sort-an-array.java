
/*
// =======================BY USING MERGE SORT================================

class Solution {
    public static void mergeSort(int[] arr, int si, int ei){
        //base case 
        if(si >= ei){
            return;
        }
        int mid = si + (ei - si)/2;

        //kaam
        mergeSort(arr, si, mid);
        mergeSort(arr, mid+1, ei);

        merge(arr, si, mid, ei);
        
    }
    public static void merge(int[] arr, int si, int mid, int ei){
        int[] temp = new int[ei-si+1];
        int i = si;
        int j = mid+1;
        int k = 0;

        while(i <= mid && j <= ei){
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++;
            } 
            else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        //left
        while(i <= mid){
            temp[k++] = arr[i++];
        }
        //right
        while(j <= ei){
            temp[k++] = arr[j++];
        }
        //transfer
        for(k=0, i=si; k<temp.length; k++, i++){  
            arr[i] = temp[k];                     
        }
    }
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length-1);
        return nums;
    }
}*/

//=========================BY USING HEAP SORT====================
class Solution {
    public static void heapify(int[] nums, int i, int size){
        int left = 2* i + 1;
        int right = 2 * i + 2;
        int maxIdx = i;

        if(left < size && nums[left] > nums[maxIdx]){
            maxIdx = left;
        }
        if(right < size && nums[right] > nums[maxIdx]){
            maxIdx = right;
        }

        if(maxIdx != i){
            int temp = nums[i];
            nums[i] = nums[maxIdx];
            nums[maxIdx] = temp;

            heapify(nums, maxIdx, size);
        }
    }

    public int[] sortArray(int[] nums) {
        //step1 - build maxHeap

        int n = nums.length;

        for(int i = n/2; i >= 0; i--){
            heapify(nums, i, n);
        }

        //step 2 push largest at end

        for(int i = n-1; i > 0; i--){
            int temp = nums[0];
            nums[0] = nums[i];
            nums[i] = temp;

            heapify(nums, 0, i);
        }

        return nums;
    }
}