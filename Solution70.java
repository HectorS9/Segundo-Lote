class Solution70 {
    public int climbStairs(int n) {
        return climb(n);
    }
    public int climb (int restantes) {

        if (restantes ==0) {
            return 1;
        }
        if (restantes <0) {
            return 0;
        }

        return climb (restantes -1) + climb(restantes -2);
    }
}