class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> x=new HashMap<>();
        for(String i:arr)
        x.put(i,x.getOrDefault(i,0)+1);
        for(String i:arr){
            if(x.get(i)==1)
            k--;
            if(k==0)
            return i;
        }
        return "";
        
    }
}