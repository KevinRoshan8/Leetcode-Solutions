class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean map[][] = new boolean[128][128];

        int n = s.length(), m = sub.length();

        for(int i=0;i<mappings.length;i++)
            map[mappings[i][0]][mappings[i][1]] = true;

        int j = n-m;
        while(j>=0){
            int i;
            for(i=j;i<j+m;i++){
                char a = s.charAt(i);
                char b = sub.charAt(i-j);

                if(a!=b && !map[b][a])
                    break;
            }

            if(i==j+m)
                return true;

            j--;
        }
        return false;
    }
}