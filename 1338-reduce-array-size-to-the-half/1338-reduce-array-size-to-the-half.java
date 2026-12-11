class Solution {
    public int minSetSize(int[] arr) {
        Arrays.sort(arr);
        int n=arr.length;
        ArrayList<Integer> x=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            int a=arr[i];
            int c=0;
            while(i<n&&arr[i]==a){
                c++;
                i++;
            }
            i--;
            x.add(c);
        }
        Collections.sort(x);
        int z=n,i;
        for(i=x.size()-1;i>=0&&z>n/2;i--){
            z-=x.get(i);
        }
        return x.size()-i-1;
    }
}