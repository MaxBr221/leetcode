package Maxbr221.github.icompas.leet57;

import java.util.HashMap;

public class StringsIsomorficas {

    public boolean isIsomorphic(String s, String t) {
        HashMap<Character, Character> string1 = new HashMap<>();
        HashMap<Character, Character> string2 = new HashMap<>();

        if(s.length() != t.length()){
            return false;
        }

        for(int i = 0; i < s.length(); i++){
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            if(string1.containsKey(c1) && string1.get(c1) != c2){
                return false;
            }
            if(string2.containsKey(c2) && string2.get(c2) != c1){
                return false;
            }
            string1.put(c1, c2);
            string2.put(c2, c1);
        }

        return true;
    }
}
