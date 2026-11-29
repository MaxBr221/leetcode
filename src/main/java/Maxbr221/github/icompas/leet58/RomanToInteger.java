package Maxbr221.github.icompas.leet58;

import java.util.HashMap;

public class RomanToInteger {
    //Entrada:
    //String s = "III";
    //Resultado: 3
    // Explicação: III = 3.
    public int romanToInt(String s) {
        HashMap<Character, Integer> romanos = new HashMap<>();
        romanos.put('I', 1);
        romanos.put('V', 5);
        romanos.put('X', 10);
        romanos.put('L', 50);
        romanos.put('C', 100);
        romanos.put('D', 500);
        romanos.put('M', 1000);
        int total = 0;
        for(int i = 0; i < s.length(); i++){
            if(i + 1 < s.length() &&
                    romanos.get(s.charAt(i)) < romanos.get(s.charAt(i + 1))){
                total -= romanos.get(s.charAt(i));
            }
            else{
                total += romanos.get(s.charAt(i));
            }
        }
        return total;
    }
}
