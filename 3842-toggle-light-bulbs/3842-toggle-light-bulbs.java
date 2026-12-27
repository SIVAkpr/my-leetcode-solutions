class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> toggleLightBulbs=new ArrayList<>();
        boolean[] bulb=new boolean[101];
        for(int i:bulbs){
            bulb[i]=!bulb[i];
        }
        for(int i=0;i<bulb.length;i++){
            if(bulb[i]==true){
                toggleLightBulbs.add(i);
            }
        }
        return toggleLightBulbs;
    }
}