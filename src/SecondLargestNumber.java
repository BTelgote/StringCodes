import java.util.Arrays;
import java.util.*;

public class SecondLargestNumber {
	
	public static void main(String args[])
	{
	List<Integer> list = Arrays.asList(12,34,23,54,65,76,87,98,23,45,65,70);
	Integer secondInteger = list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
	System.out.println(secondInteger);
	
	
}
	
}
