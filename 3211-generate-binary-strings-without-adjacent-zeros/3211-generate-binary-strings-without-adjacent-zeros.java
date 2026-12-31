class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> validStrings(int n) {
        StringBuilder sb = new StringBuilder();
        helper(n, sb);
        return ans;
    }
    public void helper(int n, StringBuilder curr){
        if(curr.length() == n) {
            ans.add(curr.toString());
            return;
        }

        curr.append('1');
        helper(n, curr);
        curr.setLength(curr.length() - 1);
        
        if(curr.isEmpty() || curr.charAt(curr.length() - 1) != '0'){
            curr.append('0');
            helper(n, curr);
            curr.setLength(curr.length() - 1);
        }
    }
}