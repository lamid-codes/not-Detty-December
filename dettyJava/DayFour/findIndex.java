public class findIndex{
	public static int indexFind(int[] find, int number){
		for(int index= 0; index < find.length; index++){
			if (find[index] == number){
				return index;
			}
		}
		return -1;
	}
	public static void main(String[] args){
		int[] newnumber = {1,2,3,4,5};
		System.out.println(indexFind(newnumber,6));
	}
}