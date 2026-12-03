
class Solution {
    public String removeDuplicateLetters(String s) {

        int[] last = new int[26];
        boolean[] visited = new boolean[26];

        // Step 1: Store last occurrence
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        StringBuilder st = new StringBuilder();

        // Step 2: Process characters
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);
            int idx = ch - 'a';

            // Already present
            if (visited[idx]) {
                continue;
            }

            // Maintain increasing order
            while (st.length() > 0 &&
                   st.charAt(st.length() - 1) > ch &&
                   last[st.charAt(st.length() - 1) - 'a'] > i) {

                char removed = st.charAt(st.length() - 1);

                visited[removed - 'a'] = false;

                st.deleteCharAt(st.length() - 1);
            }

            st.append(ch);
            visited[idx] = true;
        }

        return st.toString();
    }
}
