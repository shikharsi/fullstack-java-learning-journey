class Selection{
    public static void main(String[] args) {
        int nums[]={6,5,2,8,9,4};
        int size=nums.length;
        // int max=0;
        System.out.println("Before Sorting : ");
        for(int num:nums){
            System.out.print(num+" ");
        }

        //for finding max
        
        // for(int i=0;i<size-1;i++){
        //     max=0;
        //     for(int j=1;j<size-i-1;j++){
        //         if(nums[j]>nums[max])
        //             max=j;
        //     }
        //     int swap=nums[size-i-1];
        //     nums[size-i-1]=nums[max];
        //     nums[max]=swap;
        // }

        //for finding min

        for(int i=0;i<size-1;i++){
            int min=i;
            for(int j=i+1;j<size;j++){
                if(nums[j]<nums[min])
                    min=j;
            }
            int swap=nums[min];
            nums[min]=nums[i];
            nums[i]=swap;     
        }
        System.out.println();
        System.out.println("After Sorting : ");
        for(int num:nums){
            System.out.print(num+" ");
        }
    }
}