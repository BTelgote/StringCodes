import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.*;

public class DuplicateElements {
	public static void main(String args[])
	{
		System.out.println();
//		List<Integer> list = Arrays.asList(123, 234,345,456,123,345,546);
//		Set<Integer> uniqueElement = new HashSet<Integer>();
//		Set<Integer> duplicateElement = list.stream().filter(i-> ! uniqueElement.add(i)).collect(Collectors.toSet());
//		System.out.println(duplicateElement);
//	}
//                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    
//}


//////////////////////////////////////

List<Integer> list = Arrays.asList(282,321,312,549,282,345,282,321,312);
Set<Integer> uniqueElement = new HashSet<Integer>();
Set<Integer> duplicateElement = list.stream().filter(i-> !uniqueElement.add(i)).collect(Collectors.toSet());
System.out.println(duplicateElement);

}
}