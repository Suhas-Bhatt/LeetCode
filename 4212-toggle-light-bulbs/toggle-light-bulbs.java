import java.util.*;
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new HashSet<>();
        List<Integer> abc = new ArrayList<>();
        if(bulbs==null||bulbs.isEmpty()){
            return abc;
        }
        
        for(int i=0;i<bulbs.size();i++){
            if(set.contains(bulbs.get(i))){
                set.remove(bulbs.get(i));
            }else {
                set.add(bulbs.get(i));
            }
            

        }
        List<Integer> res = new ArrayList<>(set);
        Collections.sort(res);
        return res;
    }
}