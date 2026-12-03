public class negativeCounter{
	public static int otherLargest(int[] number){
		int negative = 0;
		for(int index = 0; index < number.length; index++){
			if (number[index] < 0){
				negative += 1;
			}
		}
		return negative;
	}
	public static void main(String[] args){
		int [] digit = {1,-2,-3,4,5};
		System.out.println(otherLargest(digit));
	}
}