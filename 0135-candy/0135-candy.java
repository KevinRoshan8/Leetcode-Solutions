class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int tot = 1, j = 0;
        int prev = 1, peak = 1;

        for(int i = 1; i < n; i++) {
            if(ratings[i] < ratings[i-1]) {
                tot += i-j+1;
                if(peak > i-j)
                    tot--;
                prev = 1;
            }
            else if(ratings[i] > ratings[i-1]) {
                tot += prev+1;
                prev++;
                j = i;
                peak = prev;
            }
            else {
                prev = 1;
                tot += 1;
                j = i;
                peak = 1;
            }
        }
        return tot;
    }
}