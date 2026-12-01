class Solution {
    
    public boolean isCycle(int root,
    boolean[] visi,
    ArrayList<ArrayList<Integer>> adj){
        Queue<Integer> seen =new LinkedList<>();
        int n =visi.length;
        
        
        Queue<Integer> bfs=new LinkedList<>();
        bfs.offer(root);
        bfs.offer(root);
        
        boolean[] temp=new boolean[n];
        
        
        
        
        while(!bfs.isEmpty()){
            int curr=bfs.poll();
            int par=bfs.poll();
            
            if(visi[curr]){
                continue;
            }
            
            // if it again reaches that we have seen on the same loop 
            // it has cycle 
            if(temp[curr]){
                return true;
            }
            
            seen.offer(curr);
            temp[curr]=true;
            
            ArrayList<Integer> nxtNode=adj.get(curr);
            
            for(int i=0;i<nxtNode.size();i++){
                
                int nxt=nxtNode.get(i);
                
                if(nxt!=par){
                    bfs.add(nxt);
                    bfs.add(curr);
                }
                
            }
            
            
            
        }
        
        
        // updating the seen nodes on the main visited array 
        for(int s:seen){
            visi[s]=true;
        }
        
        
        
        return false;
        
    }
    
    
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int n =adj.size();
        boolean[] visi=new boolean[n];
        
        
        for(int i=0;i<n;i++){
            
            if(visi[i]){
                continue;
            }
            
            
            boolean hasCycle=isCycle(i,visi,adj);
            
            
            if(hasCycle){
                // System.out.println("cycle found at : "+i);
                return true;
            }
            
            
        }
        
        
        
        
        return false;
    }
}