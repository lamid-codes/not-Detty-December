public class Fibonacci{
	public static void main(String[] args){
		int [] number = {0,1};
		int add = 0;
		while(add < 100){
			System.out.println(add);
			int numberOne = add;
			add = number[0] + number[1];
			int numberTwo = add;
			number[0] = numberOne ;
			number[1] = numberTwo;
		}
	}
}