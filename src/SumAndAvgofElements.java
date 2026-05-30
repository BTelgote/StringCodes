import java.util.*;

public class SumAndAvgofElements {
	
	public static void main(String args[])
	{
		int[] list = new int[] {23,56,12,43,56,33,45,67,78,87,65,80};
		int sum = Arrays.stream(list).sum();
		System.out.println(sum);
		
		OptionalDouble average = Arrays.stream(list).average();
		System.out.println(average);
		
	}

}
