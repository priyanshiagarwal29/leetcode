class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }

        for(int i=0;i<operations.length;i++){
            int u=operations[i][0];
            int v=operations[i][1];

            int index=map.get(u);
            map.put(v,index);
            nums[index]=v;
            map.remove(u);
        }
        return nums;
    }
}