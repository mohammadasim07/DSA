class Solution {

    List<String> st = new ArrayList<>();
    public void solve(String s ,  String out){
        if(s.length() == 0){
            st.add(out);
            return;
        }
         char ch = s.charAt(0);
        String remaining = s.substring(1);

        if(Character.isDigit(s.charAt(0))){
            solve(remaining, out + ch);
        }else{
        solve(remaining, out + Character.toLowerCase(ch));

            solve(remaining, out + Character.toUpperCase(ch));
        
        }
     
    }

    public List<String> letterCasePermutation(String s) {
         st = new ArrayList<>();

        solve(s, "");

        return st;
    }

}