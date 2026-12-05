class Solution {
    public String resultingString(String s) {

       StringBuilder sb = new StringBuilder(s);
       int i = 0;
       
        while(i+1 < sb.length()){
            int j = i+1;
            char c1 = sb.charAt(i);
            char c2 = sb.charAt(j);

            boolean isConsecutive = Math.abs(c1 - c2) == 1 || (c1 == 'a' && c2 == 'z') || (c1 == 'z' && c2 == 'a');

           if(isConsecutive){
            sb.deleteCharAt(j);
            sb.deleteCharAt(i);
               
                if(i > 0){
                    i--;
                }
           }        

           else{
            i++;
           }         
        }

      return sb.toString();    
    }
}