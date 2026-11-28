
public class ReverseString {
    public static String reverseString(String s){
        StringBuilder reverse = new StringBuilder();
        for(int i=s.length()-1; i>=0; i--){
            char ch = s.charAt(i);
            reverse.append(ch);
        }
        return  reverse.toString();
    }
    public static void main(String[] args) {
        String s = "Hello";
        System.out.println(reverseString(s));
    }
}
