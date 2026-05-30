import java.util.Arrays;
import java.util.*;

public class SortListWithLength {
	
	public static void main(String args[])
	{
		System.out.println("Sort the string with increasing order of their length");
		List<String> listOfStrings = Arrays.asList("Bindiya", "Ridansh", "Niku", "Manti", "Saru", "Chotu", "Ashu");
		listOfStrings.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::println);
		
	}

}
