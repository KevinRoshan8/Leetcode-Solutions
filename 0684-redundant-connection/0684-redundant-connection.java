class Solution {
    int parent[],size[];
    public int[] findRedundantConnection(int[][] edges) {
        int n=edges.length;
        parent=new int[n+1];
        size=new int[n+1];
        for(int i=1;i<=n;i++){
            parent[i]=i;
            size[i]=1;
        }
        for(int e[]:edges){
            int a=find(e[0]);
            int b=find(e[1]);
            if(a==b)
            return e;
            if(size[a]<size[b]){
                int t=a;
                a=b;
                b=t;
            }
            parent[b]=a;
            size[a]+=size[b];
        }
        return new int[0];
    }
    int find(int x){
        if(parent[x]==x)
        return x;
        return parent[x]=find(parent[x]);
    }
}