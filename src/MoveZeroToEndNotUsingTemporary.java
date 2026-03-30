package Day18;

public class MoveZeroToEndNotUsingTemporary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1,3,0,4,5,0,1,2};

		int z= -1;
//		int nz = z+1;
		int temp;
		for(int i =0; i<arr.length; i++) {
			if(arr[i] ==0) {
				z=i;
				break;
			}
		}
		
		if(z == -1) {
			return;
		}
		for(int nz = z+1; nz<arr.length;nz++) {
			if(nz!=0) {
			temp = z;
			z =nz; 
			nz = temp;
			z++;
			}
		}
		for(int i=0; i<arr.length; i++) {
			System.out.println(arr[i]);
		}
		
		
	}

}
