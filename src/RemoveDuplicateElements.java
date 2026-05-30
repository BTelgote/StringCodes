import java.util.Arrays;
import java.util.List;
import java.util.stream.*;

public class RemoveDuplicateElements {
	public static void main(String args[])
	{
	
		List<String> listOfElements = Arrays.asList("Bindiya", "Radhika", "Bindiya", "Monica", "Sadhana", "Shravani", "Sonali");
	    List<String> uniqueString = listOfElements.stream().distinct().collect(Collectors.toList());
	    System.out.println(uniqueString);
	}

}
