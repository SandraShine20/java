//checks if parentheses, curly braces, and square brackets are balanced using a stack.
import java.util.Stack;
class paranthesis1 {
    static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } 
            else {
                if (stack.isEmpty()) return false;
                char c = stack.pop();

                if ((ch == ')' && c != '(') ||
                    (ch == '}' && c != '{') ||
                    (ch == ']' && c != '[')) {
                    return false;
                }
            }
        }

        // If stack is empty -> balanced
        return stack.isEmpty();
    }

    // Main method to test
    public static void main(String[] args) {
        String test1 = "{[()]}";   // Balanced
        String test2 = "{[(])}";   // Not Balanced
        String test3 = "((()))";   // Balanced
        String test4 = "(()";      // Not Balanced

        System.out.println(test1 + " -> " + isBalanced(test1));
        System.out.println(test2 + " -> " + isBalanced(test2));
        System.out.println(test3 + " -> " + isBalanced(test3));
        System.out.println(test4 + " -> " + isBalanced(test4));
    }
}
     
            
            
        //     if(ch == '(')
        //     {
        //         stack.push(ch);
        //         c1++;
        //     }
        //     else if(ch == '{')
        //     {
        //         stack.push(ch);
        //         c2++;
        //     }
        //     else if(ch == '[')
        //     {
        //         stack.push(ch);
        //         c3++;
        //     }
        //     else if(ch == ')')
        //     {
        //         c1--;
        //     }
        //     else if(ch == '}')
        //     {
        //         c2--;
        //     }
        //     else if(ch == ']')
        //     {
        //         c3--;
        //     }
        // }
        // if(c1==0 && c2 ==0 && c3==0)
        // {
        //     return true;
        // }
        // else
       // return false;
  

