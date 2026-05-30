import java.util.Arrays;
import java.util.*;

public class ThreeMaxMinNumber {
	
	public static void main(String args[])
	{
		System.out.println("Three max min mumber from list");
		List<Integer> listOfInteger = Arrays.asList(60,23,45,12,34,65,78,97,36,24,79,50,53);
		System.out.println("Minimum three number");
		listOfInteger.stream().sorted().limit(3).forEach(System.out::println);
		System.out.println("Maximum thee numbers");
		listOfInteger.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);
	}

}
