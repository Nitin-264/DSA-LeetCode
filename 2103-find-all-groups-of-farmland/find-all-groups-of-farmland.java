class Solution {
    boolean[][] vis;
    List<int[]> ans;
    int m;
    int n;
    public void bfs(int i, int j , int[][] arr){
        vis[i][j] = true;
        int[] res = new int[4];
        res[0] = i;
        res[1] = j;

        Queue<int[]> qu = new LinkedList<>();
        qu.add(new int[]{i,j});

        while(qu.size()>0){
            int[] x = qu.remove();
            res[2] = Math.max(x[0],res[2]);
            res[3] = Math.max(x[1],res[3]);

            if(x[0]-1>=0 && !vis[x[0]-1][x[1]] && arr[x[0]-1][x[1]] == 1 ){
                vis[x[0]-1][x[1]] = true;
                qu.add(new int[]{x[0]-1,x[1]});
            }

            if(x[1]-1>=0 && !vis[x[0]][x[1]-1] && arr[x[0]][x[1]-1] == 1){
                vis[x[0]][x[1]-1] = true;
                qu.add(new int[]{x[0],x[1]-1});
            }

            if(x[1]+1<m && !vis[x[0]][x[1]+1] && arr[x[0]][x[1]+1] == 1){
                vis[x[0]][x[1]+1] = true;
                qu.add(new int[]{x[0],x[1]+1});
            }

             if(x[0]+1<n && !vis[x[0]+1][x[1]] && arr[x[0]+1][x[1]] == 1){
                vis[x[0]+1][x[1]] = true;
                qu.add(new int[]{x[0]+1,x[1]});
            }
        }

        ans.add(res);
    }
    public int[][] findFarmland(int[][] arr) {
        n = arr.length;
        m = arr[0].length;

        ans = new ArrayList<>();
        vis = new boolean[n][m];

        for(int i =0;i<n;i++){
            for(int j=0;j<m;j++){
                if(vis[i][j]!=true && arr[i][j]==1){
                    bfs(i,j,arr);
                }
            }
        }

        int[][] result = new int[ans.size()][4];
        int i=0;
        for(int[] ele : ans){
            result[i] = ele;
            i++;
        }
        return result;
    }
}