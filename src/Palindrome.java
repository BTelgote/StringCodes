import java.util.stream.IntStream;

public class Palindrome {
	
	public static void main(String args[])
	{
		System.out.println("Palindrome");
		String str = "ROTATOR";
		boolean isPalindrome = IntStream.range(0, str.length()/2).noneMatch(i->str.charAt(i)!= str.charAt(str.length()-i-1));
		System.out.println(isPalindrome);
		
	}

}
