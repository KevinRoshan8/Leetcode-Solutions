class Solution {
    public String resultingString(String s) {
        Stack<Integer> x=new Stack<>();

        for(char c: s.toCharArray()){
            int i=c-97;
            if(x.isEmpty()||(Math.abs(x.peek()-i)!=1 && Math.abs(x.peek()-i)!=25))
            x.push(i);
            else
            x.pop();
        } 
        StringBuilder r=new StringBuilder();
        while(!x.isEmpty()){
            int i=x.pop();
            r.append((char)(i+'a'));
        }
        return r.reverse().toString();
    }
}