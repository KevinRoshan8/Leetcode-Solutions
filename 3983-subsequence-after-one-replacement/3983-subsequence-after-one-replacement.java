class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length();
        int m=t.length();
        int l[]=new int[n];
        int r[]=new int[n];
        int j=0;
        for(int i=0;i<n;i++){
            while(j<m&&t.charAt(j)!=s.charAt(i)){
                j++;
            }
            if(j<m){
                l[i]=j;
                j++;
            }
            else
                l[i]=m+7;
        }
        if(l[n-1]!=m+7)
            return true;
        j=m-1;
        for(int i=n-1;i>=0;i--){
            while(j>=0&&t.charAt(j)!=s.charAt(i)){
                j--;
            }
            if(j>=0){
                r[i]=j;
                j--;
            }
            else
                r[i]=-7;
        }
        for(int i=0;i<n;i++){
            int p=(i==0)?-1:l[i-1];
            int nx=(i==n-1)?m:r[i+1];
            if(p!=m+7&&nx!=-7)
                if(nx-p>=2)
                    return true;
        }
        return false;
    }
}