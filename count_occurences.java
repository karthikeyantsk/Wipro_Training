public class count_occurences {
    public static void main(String[] args) {
        int[] arr = {1,2,2,2,3,4,4,4,5,5,5,6,7};
        int x = 2;
        int l=0;
        int l2=0,h2=0;
        int h=arr.length-1;
        int res = -1;
        while(l<=h){
            int mid = (l+h)/2;
            if(arr[mid] == x){
                res = mid;
                break;
            }
            else if(arr[mid] < x){
                l = mid +1;
            }
            else{
                h = mid - 1; 
            }
        }
            int left = res;
            int right = res;
            while(left > 0 && arr[left-1] == x){
                left--;
            }
            while(right<arr.length-1 && arr[right+1] == x){
                right++;
            }
        System.out.println(right-left+1);
        //TC - o log n +k 
        
    }
}
