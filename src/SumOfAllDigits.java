import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SumOfAllDigits {
	
	public static void main(String args[])
	{
		System.out.println("For sum of all digits");
		int i = 12345;
		Integer sumOfDigits = Stream.of(String.valueOf(i).split("")).collect(Collectors.summingInt(Integer::parseInt));
		System.out.println(sumOfDigits);
		
	}

}
