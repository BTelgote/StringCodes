import java.util.stream.IntStream;

public class SumOffirst10NaturalNumber {
	
	public static void main(String args[])
	{
		System.out.println();
		
		int sum =IntStream.range(1,11).sum();
		System.out.println(sum);
	}

}
