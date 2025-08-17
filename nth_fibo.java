public class nth_fibo {
    public static void main(String[] args) {
        // System.out.println(fibo(6));
        fibo(2);
    }
    private static void fibo(int n){
        int n1 = -1;
        int n2 = 1;
        int sum=0;
        for(int i=0;i<n;i++){
            sum = n1 + n2;
            n1 = n2;
            n2 = sum;
        }
        System.out.print(sum+" ");
    }
}
