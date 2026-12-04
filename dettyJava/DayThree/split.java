public class Split {
    public static String split(String sentence) {
        String newInput = "";
        for (int index = 0; index < sentence.length(); index++) {
            newInput += sentence.charAt(index);
        }
        return newInput;
    }
    public static void main(String[] args) {
        String [] sentence = "I love Programming";
        System.out.println(split(sentence));
    }
}