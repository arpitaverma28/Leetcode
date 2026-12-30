class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> hm = new HashMap<>();
        for(String s : arr){
            hm.put(s,hm.getOrDefault(s,0)+1);
        }
        int count =1;
        for(String s : arr){
            if(hm.get(s) == 1){
                if(count ==k)  return s;
                count++;
            }
        }
        return "";
    }
}