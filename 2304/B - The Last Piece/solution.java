import java.util.*;
public class Main{
	public static void solved(Scanner sc){
		String str=sc.next();
		long curr=1;
		for(int i=str.length()-1;i>=0;i--){
			if(str.charAt(i)=='S'){
				curr=2*curr+1;
			}else{
				if(curr==1){
					System.out.println(-1);
					return;
				}
				curr++;
			}
		}
		System.out.println(curr);
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int tc=sc.nextInt();
		while(tc-->0){
			solved(sc);
		}
	}
}