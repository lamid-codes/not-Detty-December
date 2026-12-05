public class evenIndex{
	public static void main(String[] args){
		String[] word = {"pineapple"};
		String account = "";
		char[] letters = word[0].toCharArray();
		for (int index = 0; index <= letters.length; index++){
			if (index % 2 == 0){
				account += letters[index];
			}
		}
		System.out.println(account);
	}
}