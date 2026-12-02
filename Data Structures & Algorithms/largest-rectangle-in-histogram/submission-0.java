class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int n = heights.length;
        int maxArea = 0;

        for(int i = 0; i <= n; i++){
            int curr = (i==n)?0:heights[i];

            while(!st.isEmpty() && heights[st.peek()]>curr){
                int height = heights[st.pop()];
                int left = st.isEmpty()?-1:st.peek();
                int weidth = i - left -1;
                maxArea = Math.max(maxArea, weidth*height);
            }
            st.push(i);
        }

        return maxArea;
    }
}
