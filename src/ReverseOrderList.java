import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ReverseOrderList {
	
	public static void main(String args[])
	{
		System.out.println("Program for reverse the list");
		List<Double> decimalNumber = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 56.98, 21.12);
		decimalNumber.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
		
	}

}
