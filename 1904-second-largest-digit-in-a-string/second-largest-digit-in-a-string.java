class Solution {
    public int secondHighest(String s) {
        int f =-1;
        int sec =-1;
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                int dig = c-'0';
                if(dig >f){
                    sec = f;
                      f=dig;
                }else{
                    if(dig<f && dig>sec){
                        sec =dig;
                    }
                }
            }

        }
        return sec;
    }
}