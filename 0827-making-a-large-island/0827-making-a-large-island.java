class Solution {
    public int largestIsland(int[][] grid) {
        int maxa=0;
        int n=grid.length;
        int m=grid[0].length;
        int c=0;

        HashMap<Integer,Integer> map=new HashMap<>();
        boolean vis[][]=new boolean[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1&&!vis[i][j]){
                c++;
                int a=dfs(i,j,grid,vis,c);
                maxa=Math.max(maxa,a);
                map.put(c,a);
                }
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                HashSet<Integer> w=new HashSet<>();
                if(grid[i][j]==0){
                    if(i>0&&grid[i-1][j]!=0)
                    w.add(grid[i-1][j]);
                    if(i<n-1&&grid[i+1][j]!=0)
                    w.add(grid[i+1][j]);
                    if(j>0&&grid[i][j-1]!=0)
                    w.add(grid[i][j-1]);
                    if(j<m-1&&grid[i][j+1]!=0)
                    w.add(grid[i][j+1]);

                    int a=1;
                    for(int k:w)
                    a+=map.get(k);
                    maxa=Math.max(a,maxa);
                }
            }
        }
        return maxa;
    }
    int dfs(int i,int j,int grid[][],boolean vis[][],int x){
        if(i<0||j<0||i==grid.length||j==grid[0].length||vis[i][j]||grid[i][j]==0)
        return 0;
        
        vis[i][j]=true;
        grid[i][j]=x;

        int a=dfs(i+1,j,grid,vis,x);
        int b=dfs(i-1,j,grid,vis,x);
        int c=dfs(i,j+1,grid,vis,x);
        int d=dfs(i,j-1,grid,vis,x);
        return 1+a+b+c+d;
    }
}