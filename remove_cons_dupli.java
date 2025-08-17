public class remove_cons_dupli {
    public static void main(String[] args) {
        String str = "aabbbccda";
        String res ="";
        StringBuilder sb = remove_cons(str,0,1);
        System.out.println(sb.toString());
    }
    private static StringBuilder remove_cons(String str,int i,int j){
        // String res ="";
        // StringBuilder sb = new StringBuilder();
        sb.append(str.charAt(0));
        if(j==str.length()-1){
            return sb;
        }
        if(str.charAt(i) == str.charAt(j)){
            sb.append(str.charAt(i));
        }
        return remove_cons(str,i+1,j+1);
    }
}
