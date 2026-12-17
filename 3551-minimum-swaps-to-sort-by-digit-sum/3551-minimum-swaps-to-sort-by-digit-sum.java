class Solution {
    public int minSwaps(int[] nums) {
        ArrayList<Pair> x=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int a=nums[i];
            int s=0;
            while(a>0){
                s+=a%10;
                a/=10;
            }
            x.add(new Pair(s,i));
        }
        Collections.sort(x,(a,b)->{
            if(a.first==b.first)
            return nums[a.second] - nums[b.second];
            return a.first-b.first;
        });

        int c=0;
        for(int i=0;i<nums.length;i++){
            while(x.get(i).second!=i){
                Collections.swap(x,i,x.get(i).second);
                c++;
            }
        }
        return c;
    }
}
class Pair{
    int first,second;
    Pair(int a,int b){
        first=a;
        second=b;
    }
}