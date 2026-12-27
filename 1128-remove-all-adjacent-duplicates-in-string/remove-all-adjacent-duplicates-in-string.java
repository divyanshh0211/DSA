class Solution {

    public String removeDuplicates(String s) {
        Stack<Character> ans = new Stack<>();

        for(int i = 0 ; i<s.length();i++){
        char ch = s.charAt(i);

         if (ans.isEmpty()) {
                ans.push(ch);
            }
            else if (ans.peek() == ch){
                ans.pop();
            }
        else{
            ans.push(ch);
        }

        
        }
        StringBuilder sb = new StringBuilder();
        for(char ch :ans){
            sb.append(ch);

        }
        return sb.toString();



        
    }
}