public class sum100{
	public static void main(String[] args){
		int count = 0;
		for (int number = 0; number <= 100; number++){
			if (number % 5 == 0){
				count += number;
			}
		}
		System.out.println(count);
	}
}