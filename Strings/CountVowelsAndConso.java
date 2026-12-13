public class CountVowelsAndConso{
    public static void CountvowelAndconso(String s){
        int vowels=0;
        int conso=0;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                vowels++;
            }else{
                conso++;
            }
        }
        System.out.println("Vowels="+vowels);
        System.out.println("Consonent="+conso);
    } 
    public static void main(String[] args) {
        String s="vIshal";
        CountvowelAndconso(s);
        
    }
}