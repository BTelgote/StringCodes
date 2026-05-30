import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.*;

public class MultipleOf5 {
	
	public static void main(String args[])
	{
		System.out.println("Multiple of 5");
		
		List<Integer> multipleoffive = Arrays.asList(12, 13, 55, 5, 25, 15, 20, 16, 29, 30, 42, 40);
		multipleoffive.stream().filter(i->i%5==0).collect(Collectors.toList()).forEach(System.out::println);
	}
}