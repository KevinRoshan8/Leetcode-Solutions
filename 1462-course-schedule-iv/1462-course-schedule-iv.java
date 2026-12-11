class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        boolean dp[][]=new boolean[numCourses][numCourses];

        for(int i=0;i<prerequisites.length;i++){
            int a=prerequisites[i][0];
            int b=prerequisites[i][1];
            dp[a][b]=true;
        }
        for(int i=0;i<numCourses;i++){
            for(int j=0;j<numCourses;j++){
                for(int k=0;k<numCourses;k++){
                    dp[i][j]|=dp[i][k]&&dp[k][j];
                }
            }
        }

        List<Boolean> x=new ArrayList<>();
        for(int i[]:queries)
        x.add(dp[i[0]][i[1]]);
        return x;
    }
}