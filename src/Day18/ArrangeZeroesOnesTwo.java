package Day18;


class ArrangeZeroesOnesTwo {
    public static void sort012(int[] arr) {
        // code here
        int i=0;
        int j=0;
        int k = arr.length - 1;
        while(j<=k){
            if(arr[j]==0){
                int temp = arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
                i++;
                j++;
            }
            else if(arr[j]==1){
                j++;
            }
            else{
                int temp = arr[j];
                arr[j]=arr[k]; 
                arr[k]=temp;
                k--;
                
            }
        }
       for(int p=0; p<arr.length; p++) {
    	   System.out.print(arr[p] +" ");
       }
    }
    
    public static void main(String[] args) {
		int[] arr = {0,1,2,0,1,2};
		sort012(arr);
	}
}