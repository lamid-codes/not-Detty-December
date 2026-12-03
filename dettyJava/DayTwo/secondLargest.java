import java.util.Scanner;
public class SecondLargest{
    public static void main(String[] number) {
        Scanner input = new Scanner(System.in);
        int[] number = new int[8];
        System.out.println("Enter numbers:");
        for (int index = 0; index < numbers.length; index++) {
            number[index] = input.nextInt();
        }
        int largest = numbers[0];
        for (int count = 1; count < number.length; count++) {
            if (number[count] > largest) {
                largest = numbers[count];
            }
        }
        int secondLargest = numbers[0];
        if (secondLargest == largest) {
            secondLargest = numbers[1];
        }
        for (int incount = 0; incount < number.length; incount++) {
            if (numbers[incount] != largest && numbers[incount] > secondLargest) {
                secondLargest = numbers[incount];
            }
        }
        System.out.println("The Second largest number is " + secondLargest);
    }
}