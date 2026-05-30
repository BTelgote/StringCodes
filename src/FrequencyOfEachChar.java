import java.util.Map;
import java.util.stream.Collectors;
import java.util.function.*;

public class FrequencyOfEachChar {
	
	public static void main(String args[])
	{
		System.out.println("Programm for the frequency of each Charachter in String");
		
		String listofString = "Java is platform independent language";
		Map<Character, Long> charCount = listofString.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		System.out.println(charCount);
	}

}
