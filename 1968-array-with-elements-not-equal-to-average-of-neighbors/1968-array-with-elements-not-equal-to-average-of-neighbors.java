class Solution {
    public int[] rearrangeArray(int[] nums) {
        int mean=0,n=nums.length;
        for(int i:nums)
        mean+=i;
        mean/=2;
        int a[]=new int[n];
        int j=0;
        Arrays.sort(nums);
        for(int i=0;i<n;i+=2)
        a[i]=nums[j++];
        for(int i=1;i<n;i+=2)
        a[i]=nums[j++];
        return a;
    }
}