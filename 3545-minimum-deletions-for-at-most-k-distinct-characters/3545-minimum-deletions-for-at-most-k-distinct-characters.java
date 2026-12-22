class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> x=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            x.put(c,x.getOrDefault(c,0)+1);
        }
        ArrayList<Integer> d=new ArrayList<>(x.values());
        Collections.sort(d);

        int z=0;
        for(int i=0;i<d.size()-k;i++)
            z+=d.get(i);

        return z;
    }
}