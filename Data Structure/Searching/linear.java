package Searching;

class linear{
    static int steps;
    public static int linearSearch(int[] nums, int tar){
        for(int i=0;i<nums.length;i++){
            steps++;
            if(tar==nums[i])
                return i;
        }
        return -1;
    }
    public static void main(String[] args) {
        int nums[]={3,7,9,10,15,18};
        int tar=18;
        steps=0;
        int result=linearSearch(nums,tar);
        if(result!=-1)
            System.out.println("Target available at this index : "+result+" and steps taken : "+steps);
        else 
            System.out.println("Target is not found");
    }
}