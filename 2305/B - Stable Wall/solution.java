import java.util.*;
 
public class Main {
    static int count(String s){
        int cnt=0;
        for(char c:s.toCharArray()){
            if(c=='#') cnt++;
        }
        return cnt;
    }
 
    static boolean solve(String[] arr,int n,int m){
        Arrays.sort(arr,(a,b)->Integer.compare(count(a),count(b)));
 
        for(int i=0;i<n-1;i++){
            for(int j=0;j<m;j++){
                if(arr[i].charAt(j)=='#' && arr[i+1].charAt(j)=='.'){
                    return false;
                }
            }
        }
        return true;
    }
 
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
 
        while(t-->0){
            int n=sc.nextInt();
            int m=sc.nextInt();
            String[] arr=new String[n];
 
            for(int i=0;i<n;i++){
                arr[i]=sc.next();
            }
 
            System.out.println(solve(arr,n,m)?"YES":"NO");
        }
    }
}