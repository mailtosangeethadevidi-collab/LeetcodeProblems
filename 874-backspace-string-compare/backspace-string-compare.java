import java.util.Stack;
class Solution {
    public boolean backspaceCompare(String s, String t) {
        // System.out.println(check(s)+"--"+check(t));
     return check(s).equals(check(t));
    }
    public static String check(String str){
    StringBuilder sb = new StringBuilder();
     int end=str.length()-1;
     int count=0;
     while(end>=0){
        char ch = str.charAt(end);
        if(ch=='#'){
          count++;
            end--;
        }
        else if(count==0){
          sb.append(ch);
            end--;
        }
        else if(count>0){
            while(count>0&&end>=0){
                if(str.charAt(end)!='#')
                {
                    count--;
                    
                }
                else{
                    count++;
                    
                }
                end--;
            }
        }
        
          
      
     
     }
     return sb.reverse().toString();      
      
    }
}