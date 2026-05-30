import java.util.stream.IntStream;

public class EvenNumber {
	public static void main(String args[])
	{
		System.out.println("EvenNumbers");
		
		IntStream.rangeClosed(1, 10).map(i->i*2).forEach(System.out::println);
				
	}

}
