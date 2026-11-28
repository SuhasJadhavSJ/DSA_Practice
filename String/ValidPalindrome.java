
public class ValidPalindrome {
    public static boolean validPalindrome(String s){
        s =s.toLowerCase();
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if (Character.isLetter(s.charAt(i))) {
                sb.append(s.charAt(i));
            }
        }

        int left = 0;
        int right = sb.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }
        
        return true;
    }
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";

        System.out.println(validPalindrome(s));
    }
}
