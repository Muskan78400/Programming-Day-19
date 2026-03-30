package Day18;
import java.util.*;

public class MoveZeroesToEnd {
	
	public static void main(String[] args) {
		int[] arr = {1,3,0,4,5,0,1,2 };
		
		List<Integer> l = new ArrayList<>();
		
		for(int i=0; i<arr.length; i++) {
			if(arr[i] != 0) {
				l.add(arr[i]);
				
			}
		}
		int s= arr.length - l.size();
		
		for(int i=0; i<s; i++) {
			l.add(0);
		} 
		System.out.println(l);    //l is temporary varibale of list type
	}

}
