import java.util.*;
public class FindFisrtNonRepeatingChar{
    public static char findfisrtNonrepeatingchar(String s){
        HashMap<Character,Integer>map=new HashMap<>();

        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch, 0)+1);
        }
        for (char ch : s.toCharArray()) {
            if (map.get(ch) == 1) {
                return ch;
            }
        }
        return ' ';

    }
    public static void main(String[] args) {
        String s="aaabbbccgrrr";
        System.out.println(findfisrtNonrepeatingchar(s));
    }
}