/*import java.util.Scanner;
public class lunch{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		for (int count = 0; count <= 15; count++){
			System.out.print("Enter number: ");
			int number = input.nextInt();
			if (number == 22){eeeeeee
			break;
			}
			for(int count2 = 0; count2 < number; count2++){
				System.out.print(" *");
			}
		}
	}
} */



/*import java.util.Scanner;
import java.util.Arrays;
public class lunch{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		int [] number = new int [15];
		for(int index = 0; index < number.length; index++){
			System.out.print("\nEnter number: ");
			number[index] = input.nextInt();
			if (number[index] == 22){
			break;
			}
			for(int index2 = 0; index2 < number[index]; index2++){
				System.out.print(" *");
			}
		}
	}
}*/









import java.util.Scanner;
import java.util.Arrays;
public class lunch{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		int count = 0;
		int newinput = 0;
		int [] number = new int[1000];
		while (newinput != 22){
			System.out.print("\nEnter number: ");
			newinput = input.nextInt();
			if (newinput >= 1 && newinput <= 15){
				number[count] = newinput;
				count++;
			}
		}
		for (int index = 0; index < count; index++) {
   			for (int innerindex = 0; innerindex < number[index]; innerindex++) {
        		System.out.print("*");
    		}
    System.out.println();
		}
	}
}
