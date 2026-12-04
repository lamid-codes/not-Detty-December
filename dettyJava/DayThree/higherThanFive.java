public class higherThanFive{
	public static void main(String[] args){
		String [] letters = {"apple","sand","Basket"};
		int account = 0;
		for (int index = 0; index < letters.length; index++){
			if (letters[index].length() >= 5){
				account++;
			}
		}
		System.out.println(account);
		
	}
}