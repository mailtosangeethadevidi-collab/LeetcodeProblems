class Solution {
    public int secondHighest(String s) {
        int fmax=-1,smax=-1;
        for(char ch : s.toCharArray()){
             if(Character.isDigit(ch)){
                int digit=ch-'0';
                if(digit>fmax){
                    smax=fmax;
                    fmax=digit;
                }
                else if(digit>smax&&digit!=fmax){
                    smax=digit;
                }

             }

        }
        return smax;
    }
}