import java.util.Arrays;
import java.util.stream.IntStream;

public class MergArrays {
	
	public static void main(String args[])

	{
		System.out.println("Merg the two arrays");
		int a[] = new int [] {7,3,9,1,2,5};
		int b[] = new int [] {0,4,2,3,9,6};
		//With duplicate sorted array
		//int c[] = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
		
		
		//without duplicate and sorted array
		int c[] = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().distinct().toArray();
		System.out.println(Arrays.toString(c));
	}

}
