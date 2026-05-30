import java.util.Arrays;
import java.util.*;

public class StartWithDigit {
	
	public static void main(String args[])
	{
		System.out.println("Strings which starts with digits");
		List<String> listString = Arrays.asList("Gate2015", "04Bindiya", "03Niku", "Radha", "Ra12" );
		listString.stream().filter(str->Character.isDigit(str.charAt(0))).forEach(System.out::println);
	}

}
