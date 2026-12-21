class Solution {
    public int[] dailyTemperatures(int[] temp) {
        Stack<Integer> s = new Stack<>();
        int res[]=new int[temp.length];
        for(int prsentDay=0;prsentDay<temp.length;prsentDay++){
            while(!s.isEmpty() && temp[prsentDay]>temp[s.peek()]){
                int coolDay=s.pop();
                res[coolDay]=prsentDay-coolDay;
            }
            s.push(prsentDay);

        }
        return res;
    }
}