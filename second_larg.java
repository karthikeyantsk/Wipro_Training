public class second_larg {
    public static void main(String[] args) {
        // int[] arr = {10,20,4,45,99};
        int[] arr = {1,1,1,1,1};
        int n = 5;
        int first_larg = 0;
        int second_larg = 0;
        for(int i=0;i<n;i++){
            first_larg = Math.max(first_larg,arr[i]);
        }
        for(int i=0;i<n;i++){
            if(arr[i]<first_larg && arr[i] != first_larg){
                second_larg = arr[i];
            }
        }
        if(second_larg == 0 ){
            System.out.println("No second largest element");
        }else{
            System.out.println(second_larg);
        }
        
    }
}
