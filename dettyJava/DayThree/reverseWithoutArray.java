public class reverseWithoutArray{
	public static void main(String[] args){
		String[] name = {"apple", "mangoe", "sand"};
		String count = "";
		for (int index = name.length - 1; index >= 0; index--){
			count += name[index] + " ";
		}
		System.out.println(count);
	}
}