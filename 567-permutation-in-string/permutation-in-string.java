import java.util.HashMap;

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1=s1.length(),n2=s2.length();
        if(n1>n2) return false;

        HashMap<Character,Integer> s1Map=new HashMap<>();
        HashMap<Character,Integer> s2Map=new HashMap<>();

        for(int i=0;i<n1;i++){
            s1Map.put(s1.charAt(i),s1Map.getOrDefault(s1.charAt(i),0)+1);
            s2Map.put(s2.charAt(i),s2Map.getOrDefault(s2.charAt(i),0)+1);
        }

        if(s1Map.equals(s2Map)) return true;

        for(int right=n1;right<n2;right++){
            char charIn=s2.charAt(right);
            s2Map.put(charIn,s2Map.getOrDefault(charIn,0)+1);

            char charOut=s2.charAt(right-n1);
            if(s2Map.get(charOut)==1){
                s2Map.remove(charOut);
            }else{
                s2Map.put(charOut,s2Map.get(charOut)-1);
            }

            if(s1Map.equals(s2Map)) return true;
        }

        return false;
    }
}