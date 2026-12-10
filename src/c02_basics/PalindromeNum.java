package c02_basics;

import java.util.Scanner;

class PalindromeNum {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();

		PalindromeNum obj = new PalindromeNum();

		if (obj.isPalindrome(n)) {
			System.out.println(n + " is a Palindrome Number");
		} else {
			System.out.println(n + " is not a Palindrome Number");
		}

	}

	public boolean isPalindrome(int n) {
		int temp = n;
		int rev = 0;
		int rem = 0;
		while (temp > 0) {
			rem = temp % 10;
			rev = (rev * 10) + rem;
			temp = temp / 10;
		}
		temp = n;
		return temp == rev;
	}
}
