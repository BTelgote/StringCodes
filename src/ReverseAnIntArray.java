import java.util.stream.IntStream;

public class ReverseAnIntArray {
	public static void main(String args) {
		
		System.out.println("Rever An Integer Array");
		int [] array = new int[] {23,34,12,34,23,56,64,54};
		int [] reversedArray = IntStream.rangeClosed(1, array.length).map(i->array[array.length-i]).toArray();
		System.out.println(reversedArray);
		
	}

}
