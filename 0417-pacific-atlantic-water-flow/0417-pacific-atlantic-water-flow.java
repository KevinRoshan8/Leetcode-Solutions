class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m=heights.length;
        int n=heights[0].length;
        boolean pacific[][]=new boolean[m][n];
        boolean atlantic[][]=new boolean[m][n];
        for(int i=0;i<m;i++){
            dfs(i,0,heights,pacific,Integer.MIN_VALUE);
            dfs(i,n-1,heights,atlantic,Integer.MIN_VALUE);
        }
        for(int i=0;i<n;i++){
            dfs(0,i,heights,pacific,Integer.MIN_VALUE);
            dfs(m-1,i,heights,atlantic,Integer.MIN_VALUE);
        }
        ArrayList<List<Integer>> r=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(pacific[i][j]&&atlantic[i][j])
                r.add(Arrays.asList(i,j));
            }
        }
        return r;
    }
    void dfs(int i,int j,int heights[][],boolean vis[][],int prev){
        if(i<0||j<0||i==heights.length||j==heights[0].length||vis[i][j]||heights[i][j]<prev)
        return;
        vis[i][j]=true;
        prev=heights[i][j];
        dfs(i+1,j,heights,vis,prev);
        dfs(i-1,j,heights,vis,prev);
        dfs(i,j-1,heights,vis,prev);
        dfs(i,j+1,heights,vis,prev);
    }
}