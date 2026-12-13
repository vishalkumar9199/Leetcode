import java.util.*;
public class CountfreqOfEachLetter{
    public static void countLetters(String s){
        HashMap<Character,Integer>map=new HashMap<>();

        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

    }
    public static void main(String[] args) {
        String s="aabbaccdc";
        countLetters(s);
    }
}