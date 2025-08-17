public class w_non_repeating_char {
    public static void main(String[] args) {
        String str = "swiss";
        // String str = "ccbp";
        int[] hash = new int[26];
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            hash[ch - 'a']++;
        }

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(hash[ch - 'a'] == 1){
                System.out.println(ch);
                break;
            }
        }
    }
}
