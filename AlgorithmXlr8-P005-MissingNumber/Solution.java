import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] nums = new long[n];
        for (int i = 0; i < n; i++) nums[i] = sc.nextLong();

        // Write your solution here.
        // Print the one number in [0, n] that is missing from nums.

        long missing = n;
        for(int i = 0; i < n; i++) {
            missing ^= i;
            missing ^= nums[i];

        }
        System.out.println(missing);
        
    }
}
