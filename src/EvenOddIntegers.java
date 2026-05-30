import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

public class EvenOddIntegers {
	
	public static void main(String args[]) {
	
		List<Integer> listOfIntegers = Arrays.asList(12, 23, 34, 12, 30, 1, 5, 8, 9, 45, 90);
		
		Map<Boolean, List<Integer>> oddEvenNumbersMap = listOfIntegers.stream().collect(Collectors.partitioningBy(i->i%2==0));
		Set<Entry<Boolean, List<Integer>>> entrySet = oddEvenNumbersMap.entrySet();
		
		for (Entry<Boolean, List<Integer>> entry : entrySet)
		{
			System.out.println("==========================");
			if(entry.getKey())
			{
				System.out.println("Even Numbers");
			}
			else {
				System.out.println("Odd Numbers");
			}
			
			System.out.println("==========================");
			List<Integer> list = entry.getValue();
			for(int i:list)
			{
				System.out.println(i);
			}
		}
	}
}
