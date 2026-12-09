class Solution {
    int i=0;

    public int calculate(String abc) {
        Stack<Character> s=new Stack<>();
        Stack<Integer> x=new Stack<>();

        x.push(0);

        for(;i<abc.length();i++){
            char c=abc.charAt(i);
            int a;

            if(c==' ')
                continue;

            else if(c=='('){
                i++;
                a=calculate(abc);
            }

            else if(c=='+'||c=='-'){
                s.push(c);
                continue;
            }

            else if(Character.isDigit(c)){
                a=0;
                while(i<abc.length() && Character.isDigit(abc.charAt(i))){
                    a=a*10+abc.charAt(i)-'0';
                    i++;
                }
                i--;
            }

            else{
                return x.pop();
            }

            if(s.isEmpty())
                x.push(a);
            else{
                char y=s.pop();
                int b=x.pop();

                if(y=='+')
                    x.push(a+b);
                else
                    x.push(b-a);
            }
        }
        return x.peek();
    }
}