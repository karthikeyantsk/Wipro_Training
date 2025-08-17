public class consecutive_duplicate {
    public static void main(String[] args) {
        String str = "aabccba";
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<str.length()-1;i++){
            if(str.charAt(i) != str.charAt(i+1)){
                sb.append(str.charAt(i));
            }
        }
        if(str.charAt(str.length()-2) != str.charAt(str.length()-1)){
            sb.append(str.charAt(str.length()-1));
        }
        System.out.println(sb.toString());
    }
}
