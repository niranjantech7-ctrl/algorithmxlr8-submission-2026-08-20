import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] nums = new long[n];
        for (int i = 0; i < n; i++) nums[i] = sc.nextLong();
             long[] result = product(nums);

        for (long x : result) {
            System.out.print(x + " ");
        }
        
    }
    static long[] product(long[] nums) {

        
        int m = nums.length;
        long[] res = new long[m];
        res[0] = 1;
        for(int l = 1; l < m; l++) {
            res[l] = res[l-1] * nums[l-1];
        }
        long rightProd = 1;
        for(int r = m-1; r >= 0; r--){
            res[r] = res[r] *rightProd;
            rightProd *= nums[r];
        }
        return res;
    }
}
