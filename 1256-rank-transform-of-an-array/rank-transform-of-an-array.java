class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int [] ans = arr.clone();
        Arrays.sort(arr);
        Map<Integer, Integer> rank = new HashMap<>();

        for(int i = 0; i< arr.length; i++){
            rank.putIfAbsent (arr[i], rank.size()+1);
        } 
        for(int j = 0; j < ans.length ; j++){
              ans[j] = rank.get(ans[j]);
        }
        return ans;
    }
}