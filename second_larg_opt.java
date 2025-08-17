public class second_larg_opt {
    public static void main(String[] args) {
        // int[] arr = {3,9,1,3,10};
        int[] arr = {1,1,1,1};
        int f_max = -1;
        int s_max = -1;
        for(int i=0;i<arr.length;i++){
            if(arr[i] > f_max && s_max < arr[i]){
                s_max = f_max;
                f_max = arr[i];
               
            }
            else if(s_max > arr[i] && f_max != arr[i]){
                s_max = arr[i];
            }
        }
        if(s_max == -1){
            System.out.println("No second Largest Element");
        }
        else{
            System.out.println(s_max);
        }
        // System.out.println(s_max);
    }
}
