class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid.length;j++){
                map.put(grid[i][j],map.getOrDefault(grid[i][j],0)+1);
            }
        }
        int r=0;
        int m=0;
        for(int i=1;i<=grid.length*grid.length;i++){
            int count=map.getOrDefault(i,0);
            if(count==2){
                r=i;
            }
            else if(count==0){
                m=i;
            }
        }
        return new int[]{r,m};
        
    }
}