class Solution {
    public int[] sortedSquares(int[] nums) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int num:nums){
            arr.add(num*num);
        }
        arr.sort(Comparator.naturalOrder());
        
        int[] res = new int[arr.size()];
        for (int i = 0; i < arr.size(); i++) {
            res[i] = arr.get(i);
        }
        return res;
    }
}