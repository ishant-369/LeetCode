class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int ans = 0;
        int l = 0;
        int r = n - 1;
        int lmax = 0;
        int rmax = 0;
        while (l < r) {
            lmax = Math.max(lmax, height[l]);
            rmax = Math.max(rmax, height[r]);

            if (lmax < rmax) {
                ans += lmax - height[l];
                l++;
            } else {
                ans += rmax - height[r];
                r--;
            }
        }

        return ans;
    }
}
// we will use a singke loop to find left 
//and right max we will compare all of them and
// store to see how much height will store 
// water cover
//int n = height.length;
// int[] lmax = new int[n];
// int[] rmax = new int[n];

// lmax[0] = height[0];//lmax[0] is first element
// rmax[n - 1] = height[n-1];//rmax[ n - 1] is last element
// for( int i=1; i<n; i++) {
// lmax[i] = Math.max(lmax[i-1], height[i]);
// }
// for( int i=n-2; i>=0; i--) {
// rmax[i] = Math.max(rmax[i+1], height[i]);
// }
// int ans = 0;
// for(int i =0; i<n; i++) {
// ans += Math.min(lmax[i], rmax[i]) - height[i];
// }
// return ans;
// }
