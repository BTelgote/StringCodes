import java.util.Arrays;
import java.util.*;

public class MinMaxNumber {
	
	public static void main(String args[])
	{
		System.out.println("Natural Order Min Max");
		List<Integer> list = Arrays.asList(12,24,13,65,20,1,5,70,78,65);
		int min = list.stream().min(Comparator.naturalOrder()).get();
		System.out.println("Minimum number is = " +min);
		int max = list.stream().max(Comparator.naturalOrder()).get();
		System.out.println("Maximum number is = " +max);
		
	}

}
