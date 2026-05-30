
import java.util.Arrays;
import java.util.stream.Collectors;

public class ReversedWord {
	
	public static void main(String args[])
	{
		String str = "Java is platform independent";
		
		String rev = Arrays.stream(str.split(" "))
		.map(word->new StringBuffer(word).reverse()).collect(Collectors.joining(" "));
		System.out.println(rev);
		
		/*
		 * String reversedStr = Arrays.stream(str.split(" ")) .map(word -> new
		 * StringBuffer(word).reverse()) .collect(Collectors.joining(" "));
		 */
System.out.println(rev);

	}

}
