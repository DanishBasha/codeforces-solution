import java.util.*;
 
public class Main {
    static int solve(int time, int gap, int start, int end, int count) {
        int cnt=1;
 
        if(time>=start && time<=end){
            time=end+1;
        }
 
        while(cnt!=count){
            if(time+gap>=start && time+gap<=end){
                time=end+1;
                cnt++;
            }else{
                time+=gap;
                cnt++;
            }
        }
 
        return time;
    }
 
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
 
        while(t-->0){
            int time=sc.nextInt();
            int gap=sc.nextInt();
            int start=sc.nextInt();
            int end=sc.nextInt();
            int count=sc.nextInt();
 
            System.out.println(solve(time,gap,start,end,count));
        }
    }
}