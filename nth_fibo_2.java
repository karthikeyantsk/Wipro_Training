public class nth_fibo_2 {
    public static void main(String[] args) {
        int ans = fibo(5);
        System.out.println(ans);
    }
    private static int fibo(int n){
        if(n<=1){
            return n;
        }
        return fibo(n-2)+fibo(n-1);
    }
}
