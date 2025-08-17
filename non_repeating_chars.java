
import java.util.LinkedHashMap;

public class non_repeating_chars{
    public static void main(String[] args) {
        LinkedHashMap<Character,Integer>map = new LinkedHashMap<>();
        String s = "aacccdfdeeebe";
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        for(char ch : map.keySet()){
            if(map.get(ch) == 1){
                System.out.println(ch);
                break;
            }
        }
    }
}