public class palindrome_recurse {
    public static void main(String[] args) {
        String str = "abbca";
        System.out.println(palind(str,0,str.length()-1));
    }
    private static boolean palind(String str,int i,int j){
        if(i>j){
            return true;
        }
        if(str.charAt(i) != str.charAt(j)){
            return false;
        }
        return palind(str,i+1,j-1);
        
    }
}
