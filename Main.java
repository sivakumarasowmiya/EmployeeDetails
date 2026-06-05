package demo;
import java.util.Arrays;
public class Main {

	public static void main(String[] args) {
		int []a=new int[] {2,1};
		Arrays.sort(a);
		for (int i:a)
		System.out.print(i+" ");
		System.out.println();
		int[]b=new int[] {1,2};
		System.out.println(Arrays.equals(a, b));
		Arrays.fill(a, 2);
		for(int i:a)
		System.out.print(i+" ");
		System.out.println();
		int cpy[]=Arrays.copyOf(a, 3);
		for(int i:cpy)
		System.out.print(i+" ");
		System.out.println();
		System.out.println(Arrays.toString(b));

	}

}
