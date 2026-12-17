// GFG- Longest Common Prefix

package c20_TCS_Codingpractice_GFG.ninja;

import java.io.PrintStream;
import java.util.Arrays;

public class LongestCommonPrefix {
	public static void main(String[] args) {
		String[] strs = { "geeksforgeeks", "geeks", "geek", "geezer" };
		LongestCommonPrefix obj = new LongestCommonPrefix();
		System.out.println(obj.longestCommonPrefix(strs));

	}

	public String longestCommonPrefix(String[] strs) {
		if (strs == null || strs.length == 0) {
			return "";
		}
		
		Arrays.sort(strs);

		String first = strs[0];
		String last = strs[strs.length - 1];
		int minLength = Math.min(first.length(), last.length());

		int i = 0;
		while (i < minLength && first.charAt(i) == last.charAt(i)) {
			i++;
		}

		return first.substring(0, i);
	}
}
