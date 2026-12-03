class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String,Integer> map1 = new HashMap<>();
        HashMap<String,Integer> map2 = new HashMap<>();
        for(String str:words1){
            map1.put(str,map1.getOrDefault(str,0)+1);
        }
        for(String str:words2){
            map2.put(str,map2.getOrDefault(str,0)+1);
        }
        int count=0;
        for(String str:words1){
          if(map1.get(str)==1 ){
            if(map2.containsKey(str)&&map2.get(str)==1){
              count++;
              map1.remove(str);
            }
          }
            
        }
        for(String str:words2){
          if(map2.get(str)==1 ){
            if(map1.containsKey(str)&&map1.get(str)==1)
              count++;
          }
            
        }
        return count;
    }
}