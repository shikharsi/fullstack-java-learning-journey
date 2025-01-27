package Searching;

class Binary{
    static int steps=0;

    //Without Recurssion

    // public static int binarySearch(int[] nums, int tar){
    //     int start=0;
    //     int end=nums.length-1;
    //     while(start<=end){
    //         steps++;
    //         int mid=(start+end)/2;
    //         if(nums[mid]==tar)
    //             return mid;
    //         else if(nums[mid]>tar)
    //             end=mid;
    //         else
    //             start=mid;
    //     }
    //     return -1;
    // }
    // public static void main(String[] args) {
    //     int nums[]={3,7,9,10,15,18};
    //     int tar=18;

    //     int result=binarySearch(nums,tar);
    //     if(result!=-1)
    //         System.out.println("Target available at this index : "+result+" and steps taken : "+steps);
    //     else 
    //         System.out.println("Target is not found");
    // }

    // with recurssion

    public static int binarySearch(int[] nums, int tar,int start,int end){
        if(start>end)
            return -1;
        int mid=(start+end)/2;
        if(tar==nums[mid]){
            return mid;
        }
        else if(nums[mid]>tar)
            return binarySearch(nums, tar, start, mid-1);
        else
            return binarySearch(nums, tar, mid+1, end);
    }
    public static void main(String[] args) {
        int nums[]={3,7,9,10,15,18};
        int tar=18;

        int result=binarySearch(nums,tar,0,nums.length-1);
        if(result!=-1)
            System.out.println("Target available at this index : "+result);
        else 
            System.out.println("Target is not found");
    }
}