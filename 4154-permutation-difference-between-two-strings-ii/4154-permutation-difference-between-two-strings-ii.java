class Solution {
    public long findPermutationDifference(String s, String t) {
        List<Integer> ls[] = new ArrayList[26]; 
        List<Integer> lt[] = new ArrayList[26]; 
        for(int i = 0; i < 26; i++) {
            ls[i] = new ArrayList<>(); 
            lt[i] = new ArrayList<>(); 
        }

        for(int i = 0; i < s.length(); i++) ls[s.charAt(i) - 'a'].add(i); 
        for(int j = 0; j < t.length(); j++) lt[t.charAt(j) - 'a'].add(j); 

        long ans = 0; 
        for(int i = 0; i < 26; i++) {
            for(int j = 0; j < ls[i].size(); j++) {
                ans += (long) Math.abs(ls[i].get(j) - lt[i].get(j)); 
            }
        }
        return ans; 
    }
}