import java.util.Scanner;
public class countEven{
	public static void main(String[] args){
	     Scanner sc = new Scanner(System.in);
	     int a = sc.nextInt();
             int b = sc.nextInt();
             int c = sc.nextInt();
             int d = sc.nextInt();
             int e = sc.nextInt();
	     int[] arr = {a,b,c,d,e};
	     int count = 0;
	     for(int i=0; i<arr.length;i++){
	         if(arr[i]%2==0){
	            count++;
	          }
	     }
	     System.out.println(count);

        }
        
}