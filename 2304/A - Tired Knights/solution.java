import java.util.*;
 
public class Main{
 
	public static void solved(Scanner input){
 
		int n=input.nextInt();
 
		int[] knights=new int[n];
 
		for(int idx=0;idx<n;idx++){
 
			knights[idx]=input.nextInt();
 
		}
 
		int maxStrength=Math.max(knights[0],knights[n-1])-1;
 
		for(int idx=1;idx<n-1;idx++) maxStrength=Math.max(maxStrength,knights[idx]-2);
 
		System.out.println(maxStrength);
 
	}
 
	public static void main(String[] args){
 
		Scanner input=new Scanner(System.in);
 
		int tests=input.nextInt();
 
		while(tests-->0){
 
			solved(input);
 
		}
 
	}
 
}