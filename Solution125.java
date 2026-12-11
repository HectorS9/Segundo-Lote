import java.text.Normalizer;

class Solution125 {
    public boolean isPalindrome(String s) {
        
        s=s.toLowerCase();
        s=Normalizer.normalize(s,Normalizer.Form.NFD);
        s=s.replaceAll("\\p{M}", "");

        StringBuilder limpio = new StringBuilder();
        for (int i=0; i<s.length();i++){
            char c= s.charAt(i);
            if (Character.isLetterOrDigit(c)){
                limpio.append(c);
            }
        }
        int i=0;
        int j=limpio.length()-1;

        while(i<j){
            if(limpio.charAt(i) != limpio.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
    return true;
    }
}