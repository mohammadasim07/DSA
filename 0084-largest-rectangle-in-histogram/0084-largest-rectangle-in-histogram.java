import java.util.*;

class Solution {
    public int largestRectangleArea(int[] h) {

        int[] left = new int[h.length];
        int[] right = new int[h.length];

        int n = h.length;

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            while (st.size() > 0 && h[st.peek()] >= h[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                left[i] = -1;
            } else {
                left[i] = st.peek();
            }

            st.push(i);
        }

        st.clear();

        for (int i = n - 1; i >= 0; i--) {

            while (st.size() > 0 && h[st.peek()] >= h[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                right[i] = n;
            } else {
                right[i] = st.peek();
            }

            st.push(i);
        }

        int area = 0;

        for (int i = 0; i < n; i++) {

            int b = right[i] - left[i] - 1;
            int l = h[i];

            area = Math.max(area, b * l);
        }

        return area;
    }
}