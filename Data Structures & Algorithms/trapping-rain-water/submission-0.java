class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] R_max = new int[n];
        Stack<Integer> stack = new Stack<>();

        for(int i=n-1; i>=0; i--){
            while(!stack.isEmpty() && stack.peek()<height[i]){
                stack.pop();
            }

            if(stack.isEmpty()){
                R_max[i] = 0;
                stack.push(height[i]);
            }
            else R_max[i] = stack.peek();
        }

        int water = 0;
        int L_max = height[0];

        for(int i=1; i<n; i++){
            L_max = Math.max(L_max, height[i]);
            int min = Math.min(L_max, R_max[i]);
            
            water += Math.max(0,(min-height[i]));
        }

        return water;
    }
}
