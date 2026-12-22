class Solution {
    public int minDeletion(String s, int k) {
        int freq[]=new int[26];
        int totalunique=0;
        for(char ch : s.toCharArray()){
         if(freq[ch-'a']==0)
            totalunique++;
          freq[ch-'a']+=1;
        }
        Arrays.sort(freq);
          System.out.println(Arrays.toString(freq)+" =="+totalunique);
        if(totalunique<=k)
           return 0;
        int count=0;
        for(int freqOfEle:freq){
            if(freqOfEle==0)
               continue;
            totalunique--;
            
            count+=freqOfEle;
             if(totalunique<=k)
                   return count;
        }

        return count;
    }
}