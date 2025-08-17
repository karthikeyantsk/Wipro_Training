    public class even_odd_split_sum {
        public static void main(String[] args) {
            int ip1 = 1234;
            int ip2 = 3456;
            int ip3 = 1027;
            int ip4 = 13;
            // int odd = 0;
            // int even = 0;
            int[] arr = new int[2];
            even_odd(ip1,arr);
            even_odd(ip2,arr);
            even_odd(ip3,arr);
            if(ip4 % 2 == 0){
                System.out.println(arr[0] - arr[1]);
            }
            else{
                System.out.println(arr[1] - arr[0]);
            }

        }
        private static void even_odd(int input,int arr[]){
            while(input != 0){
                int rem = input % 10;
                if(rem % 2 == 0){
                    arr[0] += rem;
                }
                else{
                    arr[1] += rem;
                }
                input /= 10;
            }
        }
    }
