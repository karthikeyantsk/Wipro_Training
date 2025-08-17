public class first_repeated_3 {
    public static void main(String[] args) {
        int[] arr =  {5, 3, -1, 2, 3, 7, 8};
        int max = Integer.MIN_VALUE;
        int ans = -1;
        for(int i : arr){
            max = Math.max(max,i);
        }
        int[] hash = new int[max+1];
        if(max <= 0){
            System.out.println(0);
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i] > 0){
                hash[arr[i]]++;

            }
        }
        for(int i=arr.length-1;i>=0;i--){
            if(hash[arr[i]] >= 2){
                ans = arr[i];
                break;
            }
        }
        
        if(ans == -1){
            for(int i=arr.length-1;i>=0;i--){
                if(arr[i] > 0){
                    ans = arr[i];
                    break;
                }
            }
        }
        System.out.println(ans);
    }
}
