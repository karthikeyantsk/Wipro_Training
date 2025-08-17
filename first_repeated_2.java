public class first_repeated_2 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 0, 5, 2, -1};
        int max = Integer.MIN_VALUE;
        int ans = -1;
        int cnt = 0;
        for(int i : arr){
            max = Math.max(max,i);
        }
        int[] hash = new int[max+1];
        for(int i=0;i<arr.length;i++){
            if(arr[i] > 0){
                hash[arr[i]]++;
            }
            else if(arr[i] <= 0){
                cnt++;
            }
            else if(hash[arr[i]] == 2){
                ans = arr[i];
                break;
            }
        }
        if(cnt == arr.length){
            ans = 0;
        }
        else if(ans == -1){
            for(int i= arr.length-1;i>=0;i--){
                if(arr[i] > 0){
                    ans = arr[i];
                    break;
                }
            }
        }
        System.out.println(ans);
    }
}
