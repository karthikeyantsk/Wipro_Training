import java.util.*;
public class first_repeated{
    public static void main(String[] args){
        int[] arr = {1,2,0,5,2,-1};
        int cnt = 0;
        int ans = -1;
        HashSet<Integer>set = new HashSet<>();
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i] <= 0){
                cnt++;
                continue;
            }
            if(set.contains(arr[i])){
                ans = arr[i];
                break;
            }
            set.add(arr[i]);
        }

        if(cnt == arr.length){
            ans = 0;
        }
        else if(ans == -1){
            for(int j=arr.length-1;j>=0;j--){
                if(arr[j] > 0){
                    ans = arr[j];
                    break;
                }
            }
        }   
        System.out.println(ans);
    }
}