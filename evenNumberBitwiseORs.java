class Solution {
    public int evenNumberBitwiseORs(int[] nums) {
        int res=0;
        for(int nu:nums){
            if(nu%2==0){
                res|=nu;
            }
        }
        return res;
    }
}
