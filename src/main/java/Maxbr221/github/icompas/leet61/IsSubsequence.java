package Maxbr221.github.icompas.leet61;

public class IsSubsequence {

    public boolean isSubsequence(String s, String t) {
        if (s.isEmpty()){
            return true;
        }
        int cont = 0;
        for(int i = 0; i < t.length(); i++){
            if(s.charAt(cont) == t.charAt(i)){
                cont++;
                if(cont == s.length()){
                    return true;
                }
            }
        }return false;

    }
}
