public class remove_x {
    public static void main(String[] args) {
        String str = "xxabxxx";
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            System.out.print(remove_x(ch));
        }
    }
    private static StringBuilder remove_x(char ch){
        StringBuilder sb = new StringBuilder();
        if(ch != 'x'){
            // SoftBevelBorder.remove
            // str+=ch;
            sb.append(ch);
        }
        return sb;

    }
}
