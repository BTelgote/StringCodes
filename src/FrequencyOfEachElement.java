import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.*;

public class FrequencyOfEachElement {
	
	public static void main(String args[])
	{
		System.out.println("Program for the frequency of each element");
		List<String> listOfElements = Arrays.asList("Goa", "Panjim", "Raigad", "Goa", "Lonavala", "Panjim", "Raigad", "Oras");
		Map<String, Long> countElements = listOfElements.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(countElements);
	}

}
