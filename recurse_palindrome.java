public class recurse_palindrome {
    public static void main(String[] args) {
        String str = "abca";
        System.out.print(palindrome_checker(str));

    }
    private static boolean palindrome_checker(String str){
        // char ch = str
        int l = 0;
        int r = str.length()-1;
        while(l<=r){
            if(str.charAt(l) != str.charAt(r)){
                break;
            }
            l++;
            r--;
            
        }
        return true;


    }

}
