class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        Collections.sort(bulbs);
        int i = 0;
        while(i < bulbs.size() - 1){
            if(bulbs.get(i) == bulbs.get(i + 1)){
                bulbs.remove(i);
                bulbs.remove(i);
            }else{
                i++;
            }
        }
        return bulbs;
    }
}