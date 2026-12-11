class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for(Character ch: s.toCharArray()){
            if(ch=='(' || ch=='{' || ch=='['){
                stack.push(ch);
            }else if(ch==')' || ch=='}' || ch==']'){
                if(stack.empty()){
                    return false;
                }
                if(ch==')' && stack.pop()!='(')
                  return false;
                else if(ch=='}' && stack.pop()!='{')
                  return false;
                else if(ch == ']' && stack.pop()!='['){
                    return false;
                }
                
            }
        }
         if(!stack.empty()){
            return false;
        }
        return true;
    }
}
