class Solution {
    public int numJewelsInStones(String jewels, String stones) {
       HashMap<Character,Integer>map=new HashMap<>();
       for(int i=0;i<jewels.length();i++){
            char num=jewels.charAt(i);
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int count=0;
        for(int i=0;i<stones.length();i++){
            char val=stones.charAt(i);
            if(map.containsKey(val)){
                count++;
            }
        }
        return count;
    }
}