package apps;
import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Pattern;

public class ExpressionEvaluator<E> {
    private static final Pattern UNSIGNED_DOUBLE = Pattern.compile("((\\d+\\.?\\d*)|(\\.\\d+))([Ee][-+]?\\d+)?.*?");
    private static final Pattern CHARACTER = Pattern.compile("\\S.*?");

    public static String toPostfix(String expression){
        if (expression == null || expression.trim().isEmpty()){
            return null;
        }
        
        //StringBuilder postfix = new StringBuilder();
        String result = "";
        Stack<Character> stack = new Stack<>();

        /*for (char c : expression.toCharArray()){
            if(c == ' '){
                continue;
            }

            if (isOperator(c)){
                while (!stack.isEmpty() && stack.peek() != '(' && higherPrecedence(c, stack.peek())) {
                    postfix.append(stack.pop());
                    postfix.append(' ');
                }
                stack.push(c);
            } else if (c == '('){
                stack.push(c);
            } else if (c == ')'){
                while(!stack.isEmpty() && stack.peek() != '('){
                    
                    
                    postfix.append(stack.pop());
                    postfix.append(' ');
                }

                if (stack.isEmpty()){
                    return null;
                }

                stack.pop();
            }else {
                postfix.append(c);
                postfix.append(' ');
            }
        }
        while(!stack.isEmpty()){
            if (stack.peek() == '('){
                return null;
            }
            postfix.append(stack.pop());
            postfix.append(' ');
        } */
        for(int i = 0; i < expression.length(); i++){
            char c = expression.charAt(i);
            if (Character.isWhitespace(c)){
                continue;
            }

            if(isOperator(c)){
                while(!stack.isEmpty() && higherPrecedence(c, stack.peek())){
                    result += stack.pop() + " ";
                }
                stack.push(c);
            } else if (c == ')'){
                char x = stack.pop();
                while (x!= '('){
                    result += x + " ";
                    x = stack.pop();
                }
            } else if (c == '('){
                stack.push(c);
            }else{
                result += c + " ";
            }


        }
        for (int i = 0; i < stack.size(); i++){
            result += stack.pop();
            
        }



        //return postfix.toString().trim();
        return result;
    }

    public static double evaluate(String postfixExpression){
        Stack<Double> stack = new Stack<>();
        try (Scanner scanner = new Scanner(postfixExpression)) {
            while (scanner.hasNext()){
                if(scanner.hasNext(UNSIGNED_DOUBLE)){
                    stack.push(scanner.nextDouble());
                } else if(scanner.hasNext(CHARACTER)){
                    char operator = scanner.next().charAt(0);
                    double y = stack.pop();
                    double x = stack.pop();

                    double z = performOperation(x, y, operator);
                    stack.push(z);
                }
            }
        }

        return stack.pop();
    }

    private static boolean higherPrecedence(char current, char top){
        return (top == '*' || top == '/');
    }

    public static double performOperation(double x, double y, char operator){
        if (operator == '+'){
            return x + y;
        }
        else if (operator == '-'){
            return x - y;
        }
        else if (operator == '*'){
            return x * y;
        }
        else if (operator == '/'){
            return x / y;
        }
        else{
            System.out.println("operator doesn't exist");
            return Double.NaN;
        }
    }

    private static boolean isOperator(char c){
        return c == '+' || c == '-' || c == '*' || c == '/';
    }
}
