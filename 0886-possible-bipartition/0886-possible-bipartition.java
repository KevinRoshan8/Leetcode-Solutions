class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        ArrayList<Integer> x[]=new ArrayList[n+1];
        boolean v[]=new boolean[n+1];
        int c[]=new int[n+1];

        for(int i=1;i<n+1;i++)
        x[i]=new ArrayList<>();

        for(int e[]:dislikes){
            x[e[0]].add(e[1]);
            x[e[1]].add(e[0]);
        }
        for(int i=1;i<n+1;i++){
            if(!v[i]&&!dfs(i,x,0,c,v))
            return false;
        }
        return true;
    }
    boolean dfs(int i,ArrayList<Integer> x[],int color,int c[],boolean v[]){
        v[i]=true;
        c[i]=color;
        for(int j:x[i]){
            if((!v[j]&&!dfs(j,x,1-color,c,v))||(c[i]==c[j]))
            return false;
        }
        return true;
    }
}