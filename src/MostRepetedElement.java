import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostRepetedElement {
	
	public static void main(String args[])
	{
		System.out.println("Most repeated emement from an arrya");
		List<String> list = Arrays.asList("Pen", "Erasor", "Pencil", "Sharpner", "Pen", "Pen", "NoteBook", "Calci" );
		Map<String, Long> countElement = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		 Entry<String, Long> mostFrequentElement = countElement.entrySet().stream().max(Map.Entry.comparingByValue()).get();
         
	        System.out.println("Most Frequent Element : "+mostFrequentElement.getKey());
	         
	        System.out.println("Count : "+mostFrequentElement.getValue());
	}

}
