import java.util.*;
import java.util.stream.Collectors;
public class DuplicateChar {
	public static void main(String args[])
	{
		System.out.println("Duplicate ");
		String str = "Java is platform independent".replaceAll("\\s+", " ").toLowerCase();
		Set<String> uniqueChar = new HashSet<>();
		Set<String> duplicateChar = Arrays.stream(str.split(" ")).filter(ch -> ! uniqueChar.add(ch)).collect(Collectors.toSet());
		System.out.println(duplicateChar);
		
	}

}
