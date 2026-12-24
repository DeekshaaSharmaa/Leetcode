class Solution {
    public List<Integer> getRow(int rowIndex) {
        int idx = rowIndex;
        List<List<Integer>> ans = new ArrayList<>();
        for(int i= 0; i <= idx ;i++){
            List<Integer> row = new ArrayList<>();
            for(int j = 0; j<= i; j++){
                if(j==0 || j == i){
                    row.add(1);
                }
                else{
                    row.add(ans.get(i-1).get(j-1) + ans.get(i-1).get(j));
                    
                }
            }if(i == rowIndex){
                        return row;
                    }
           
                ans.add(row);
            
            
        }
        return ans.get(rowIndex);

    }
}