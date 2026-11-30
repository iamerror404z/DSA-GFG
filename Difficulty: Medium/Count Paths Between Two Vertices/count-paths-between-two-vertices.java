class Solution {
    
    static int mod=(int)1e9+7;
    
    public int dfs(int curr,int target,int[] memo,
    ArrayList<ArrayList<Integer>> adj){
        
        if(curr==target){
            return 1;
        }
        
        
        if(memo[curr]!=-1){
            return memo[curr];
        }
        
        
        long paths=0;
        
        ArrayList<Integer> next=adj.get(curr);
        
        
        for(int n:next){
            
            paths+=dfs(n,target,memo,adj);
            paths%=mod;
            
        }
        
        
        
        return memo[curr]=(int)paths;
    }
    
    
    
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        
        int n =adj.size();
        int[] memo=new int[n];
        
        Arrays.fill(memo,-1);
        
        
        
        
        
        return dfs(u,v,memo,adj); 
    }
}