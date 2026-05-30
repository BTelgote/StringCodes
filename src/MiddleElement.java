import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.*;

public class MiddleElement {
	public static void main(String args[])
	{
		//List <Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
		//list.stream().filter(n->n%2==0).collect(Collectors.toList()).forEach(System.out::println);
		IntStream stream = IntStream.range(0, 100);
		stream.filter(n->n%2==0).forEach(System.out::println);
		
		
		
	}

}
