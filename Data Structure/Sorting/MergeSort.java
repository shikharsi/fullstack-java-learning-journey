public class MergeSort {

    public static void mergeSort(int[] nums,int low,int high){
        if(low<high){
            int mid=(low+high)/2;
            mergeSort(nums, low, mid);
            mergeSort(nums, mid+1, high);
            merge(nums,low,mid,high);
        }
    }

    private static void merge(int[] nums,int low,int mid,int high){
        int n1=mid-low+1; 
        int n2=high-mid;

        int[] lArr=new int[n1];
        int[] rArr=new int[n2];

        for(int p=0;p<n1;p++){
            lArr[p]=nums[low+p];
        }

        for(int p=0;p<n2;p++){
            rArr[p]=nums[mid+1+p];
        }

        int i=0;
        int j=0;
        int k=low;
        
        while(i<n1 && j<n2){
            if(lArr[i]<=rArr[j]){
                nums[k]=lArr[i];
                i++;
            }
            else{
                nums[k]=rArr[j];
                j++;
            }
            k++;
        }

        while(i<n1){
            nums[k]=lArr[i];
                i++;k++;
        }
        while(j<n2){
            nums[k]=rArr[j];
                j++;k++;
        }
    } 
    public static void main(String[] args) {
        int nums[]={6,5,2,8,9,4};
        System.out.println("Before Sorting : ");
        for(int num:nums){
            System.out.print(num+" ");
        }

        mergeSort(nums,0,nums.length-1);
        
        System.out.println();
        System.out.println("After Sorting : ");
        for(int num:nums){
            System.out.print(num+" ");
        }
    }
}
