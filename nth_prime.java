public class nth_prime{
    public static void main(String[] args) {
        int n = 10;
        int count = 0;
        boolean pr = true;
        if(n<=1){
            pr = false;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                pr = false;
                break;
                // if(count==2){
                //     System.out.println();
                // }
            }
        }
        if(pr){
            System.out.println("Its IS prime number");
        }else{
            System.out.println("Its Not A Prime Number");
        }
        }

    }
