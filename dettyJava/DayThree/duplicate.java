public class duplicate{
	public static int [] removeDuplicateln(int[] digits){
		int count = 0;
		for(int index = 0; index < digits.length; index++){
			int seen = 0;
			for (int inner = 0; inner < index; inner++){
				if (digits[inner] == digits[index]){
					seen++;
					count += numbers[index];
				}
				if(seen == 0){
					count += digit[index];
				}
			}
		}
		return digit[index];
	}
	public static void main(String[] args){
		int[] main = {1,2,3,4,4,4};
		System.out.println(removeDuplicateln(main));
	}
}