import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
 
            int[] dp = new int[n + 1];
            int[] prefixMax = new int[n + 1];
 
            Arrays.fill(dp, -1000000);
 
            dp[0] = 0;
            prefixMax[0] = 0;
 
            for (int i = 1; i <= n; i++) {
 
                if (s.charAt(i - 1) == 'B') {
                    dp[i] = dp[i - 1] + 1;
                }
 
                if (i >= 2) {
                    if (s.charAt(i - 2) == 'R' ||
                        s.charAt(i - 1) == 'R') {
                        dp[i] = Math.max(dp[i], dp[i - 2] + 1);
                    }
                }
 
                if (i >= 3) {
                    dp[i] = Math.max(dp[i], prefixMax[i - 3] + 1);
                }
 
                prefixMax[i] = Math.max(prefixMax[i - 1], dp[i]);
            }
 
            System.out.println(dp[n]);
        }
 
        sc.close();
    }
}