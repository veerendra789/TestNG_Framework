package java_assesment;
import java.util.*;
public class braceschecker {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String s=sc.nextLine();
        int cnt=0;
        boolean isvalid=false;
        Stack<Character>  st=new Stack<>();
        for(char c:s.toCharArray()){
            if(c=='(' || c=='{' || c=='['){
                st.push(c);
                cnt=Math.max(cnt,st.size());
            }
            else if(c==')' ||c=='}' || c==']'){
                if(st.isEmpty()){
                    isvalid=false;
                    break;
                }
                char top=st.peek();
                if((c==')' &&top=='(') || (c=='}' && c=='{') || (c==']' && c==']')){
                    isvalid=false;
                    break;
                }
            }
        }
        if(!st.isEmpty()){
            isvalid=false;
        }
        if(isvalid){
            System.out.println("Valid " + cnt);
        }
        else{
            System.out.println("Non Valid "+cnt);
        }
    }
}
