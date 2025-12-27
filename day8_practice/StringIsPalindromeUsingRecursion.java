package day8_practice;

public class StringIsPalindromeUsingRecursion {

	public static void main(String[] args) {
		String str = "nitina";
		if(isPalindrome(str, 0, str.length()-1)) {
			System.out.println("String is Palindrome");
		}
		else {
			System.out.println("String is not a Palindrome");
		}
	}

	private static boolean isPalindrome(String str, int left, int right) {
		if(left >= right) return true;
		if(str.charAt(left) != str.charAt(right)) return false;
		return isPalindrome(str, left+1, right-1);
	}

}
