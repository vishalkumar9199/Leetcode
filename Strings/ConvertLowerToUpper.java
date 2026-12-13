public class ConvertLowerToUpper{
    public static String convertLetter(String s){
         StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ch = (char) (ch - 32);
            }

            sb.append(ch);
        }
        return sb.toString();
    }
     public static String convertUpperToLower(String s){
         StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch >= 65 && ch <= 90) {
                ch = (char) (ch + 32);
            }

            result.append(ch);
        }
        return result.toString();
    }
    public static void main(String[] args) {
        String s="vIshAl";
        System.out.println(convertLetter(s));
        System.out.println(convertUpperToLower(s));
    }
}