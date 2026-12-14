import java.util.*;

class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }

        HashMap<Character, Integer> scount = new HashMap<>();
        HashMap<Character, Integer> tcount = new HashMap<>();   
        for (int i=0;i<s.length();i++){
            if(scount.containsKey(s.charAt(i))) {
                scount.put(s.charAt(i), scount.get(s.charAt(i)) + 1);
            } else {
                scount.put(s.charAt(i), 1);
            }

            if(tcount.containsKey(t.charAt(i))) {
                tcount.put(t.charAt(i), tcount.get(t.charAt(i)) + 1);
            } else {
                tcount.put(t.charAt(i), 1);
            }
            // if(scount.containsKey(s.charAt(i)) ){
            //     scount.put(s.charAt(i),scount.get(s.charAt(i))+1);
            // }else if(tcount.containsKey(t.charAt(i))){
            //      tcount.put(t.charAt(i),tcount.get(t.charAt(i))+1);
            // }else{
            //     scount.put(s.charAt(i),1);
            //     tcount.put(t.charAt(i),1);
            // }
        }
       for(Character x : scount.keySet()){
            if(!tcount.containsKey(x)){
                return false;
            }
            else if(!tcount.get(x).equals(scount.get(x))){
                return false;
            }
        }
    return true;
    }
}


//better 
class Solution {
    public boolean isAnagram(String s, String t) {
     if(s.length()!= t.length()){
        return false;
     }   
     int i;
     int h1[] = new int[26];
     int h2[] = new int[26];
     for(i=0; i<s.length();i++){
        char ch = s.charAt(i);
        h1[ch-'a']++;
     }
     for(i=0; i<t.length();i++){
        char ch=t.charAt(i);
        h2[ch-'a']++;
     }
     for(i=0; i<26; i++){
        if(h1[i]!=h2[i]){
            return false;
        }
     }
      return true;
    }
}