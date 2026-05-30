import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.*;

public class CharCount {
	public static void main(String ars[])
	{
	// String s = "Bindiya";

//	 Map<Character,Long> charCount = s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//	 System.out.println(charCount);
	 
	/* Map<Character, Long> charCount = s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
	 System.out.println(charCount);
	 
	}*/
	 
	// Map<Character,Long> charCount = s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
	// System.out.println(charCount);
	//}
//}

String s = "Ridansh";

Map<Character,Long> charCount = s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
System.out.println(charCount);
	}
}
