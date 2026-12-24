class Solution {
    public List<Integer> getRow(int rowIndex) {
        int idx = rowIndex;
        List<Integer> ans = new ArrayList<>();
        for(int i= 0; i <= idx ;i++){
            ans.add(1);
            for(int j = i-1; j>= 1 ; j--){
                ans.set(j,ans.get(j) + ans.get(j-1));
            }
            
    }
    return ans;
}
}