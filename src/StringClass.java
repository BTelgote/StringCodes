//import java.util.ArrayList;
//import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringClass {
	public static void main(String args[])
	{
	String str = "Bindiya";
	//List<String> list = new ArrayList<String>();
	
	str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	System.out.print(true);
	

}
}
