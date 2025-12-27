package day8_practice;

public class ReverseStringUsingRecursion {

	public static void main(String[] args) {
		String str = "abcde";
		String reverse = reverseString(str);
		System.out.println("Reverse: " + reverse);
	}

	private static String reverseString(String s) {
		if(s.length() == 1) return s;
		return s.charAt(s.length()-1) + reverseString(s.substring(0, s.length()-1));
	}

}
