public class QuickSort {

    public static void quickSort(int[] nums,int low,int high){
        if(low<high){
            int pi=partition(nums,low,high);
            // System.out.println(low+"->"+high+" =>"+pi);
            quickSort(nums, low, pi-1);
            quickSort(nums, pi+1, high);
        }
    }

    private static int partition(int[] nums,int low,int high){
        int i=low-1;
        int pivot=high;
        for(int j=low;j<high;j++){
            if(nums[j]<nums[pivot]){
                i++;
                int temp=nums[j];
                nums[j]=nums[i];
                nums[i]=temp;
            }
        }
        int temp=nums[i+1];
        nums[i+1]=nums[pivot];
        nums[pivot]=temp;

        return i+1;
    } 
    public static void main(String[] args) {
        int nums[]={6,5,2,8,9,4};
        System.out.println("Before Sorting : ");
        for(int num:nums){
            System.out.print(num+" ");
        }

        quickSort(nums,0,nums.length-1);
        
        System.out.println();
        System.out.println("After Sorting : ");
        for(int num:nums){
            System.out.print(num+" ");
        }
    }
}
