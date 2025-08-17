public class Linear_search {
    public static void main(String[] args) {
        int arr[] = {9,8,10};
        int x = 8;
        boolean element_present = lin_search(arr,x);
        System.out.println(element_present);
        
    }
    private static boolean lin_search(int[] arr,int x){
        for(int i=0;i<arr.length;i++){
            if(arr[i] == x){
                return true;
            }
        }
        return false;
    }
}
