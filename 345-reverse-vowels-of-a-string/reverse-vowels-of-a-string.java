class Solution {
    public String reverseVowels(String s) {
      char arr[]=s.toCharArray();

       int l=0;
       int r= s.length()-1;
       while(l<r){
        
          if(isvowel(arr[l])&&isvowel(arr[r])){
                char temp=arr[l];
                arr[l]=arr[r];
                arr[r]=temp;
                l++;
                r--;
          }
          if(!isvowel(arr[l]))
             l++;
        if(!isvowel(arr[r]))
          r--;
       }
       return new String(arr);
    }
    public static boolean isvowel(char ch ){
        return "AEIOUaeiou".contains(ch+"");
    }
}