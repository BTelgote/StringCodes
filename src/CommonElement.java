import java.util.Arrays;
import java.util.*;

public class CommonElement {
	
	public static void main(String args[])
	{
		System.out.println("Common Elements");
		List<Integer> list1 = Arrays.asList(23,98,67,76,43,62,86);
		List<Integer>  list2 = Arrays.asList(84,78,67,74,23,86,90);
		
		list1.stream().filter(list2::contains).forEach(System.out::println);
		
	}

}
