public class nth_prime_2 {
    public static void main(String[] args) {
        int n = 10;
        int a[] = getNthPrimes(n);
        System.out.println(a[a.length-1]+" ");

    }
    private static int[] getNthPrimes(int n){
        int cnt = 0;
        int num = 2;
        int[] arr = new int[n];
        while(cnt < n){
            if(prime_checker(num)){
                arr[cnt] = num;
                cnt++;
            }
            num++;
        }
        return arr;

    }
    private static boolean prime_checker(int n){
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
