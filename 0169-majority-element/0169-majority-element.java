public class Solution {
    public int majorityElement(int[] num) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = num.length;
        for(int i=0;i<n;i++){
            if(map.containsKey(num[i])){//true
                map.put(num[i],map.get(num[i])+1);
            }
            else{//false
                map.put(num[i],  1);
            }
        }
        for(int key : map.keySet()){
            if(map.get(key)>n/2){
               return key;
            }
        }
       return -1;
    }
}