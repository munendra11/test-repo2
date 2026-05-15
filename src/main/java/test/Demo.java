package test;

import java.util.Arrays;
import java.util.HashSet;

public class Demo {

	public static void isReversString(String name) {

		String reversed = new StringBuffer(name).reverse().toString();
		System.out.println(reversed);

	}

	public static void isReversStringOptimized(String name) {

		String reversed2 = "";
		for (int i = name.length() - 1; i >= 0; i--) {
			reversed2 += name.charAt(i);
		}
		System.out.println(reversed2);
	}

	public static void isAnagram(String s1, String s2) {

		char[] a = s1.toCharArray();
		char[] b = s2.toCharArray();

		Arrays.sort(a);
		Arrays.sort(b);

		boolean check = Arrays.equals(a, b);

		if (check) {
			System.out.println("true");
		} else {
			System.out.println("false");
		}
	}

	public static void isAnagramOptimized(String s1, String s2) {

		if (s1.length() != s2.length()) {
			System.out.println("false");
		}

		int[] count = new int[256];
		for (int i = 0; i < s1.length(); i++) {
			count[s1.charAt(i)]++;
			count[s2.charAt(i)]--;
		}
		boolean check = false;
		for (int num : count)
			if (num != 0) {
				check = false;
			} else {
				check = true;
			}
		System.out.println("check " + check);

	}

	public static void isArmstrong(int num) {

		int org_num = num;
		int sum = 0;

		while (num > 0) {
			int digit = num % 10;
			sum += digit * digit * digit;
			num /= 10;
		}
		if (org_num == sum) {
			System.out.println("true");
		} else {
			System.out.println("false");
		}

	}

	public static void isCountVowels(String words) {

		words = words.toLowerCase();

		int vowel_count = 0;
		int other_count = 0;

		for (int i = 0; i < words.length(); i++) {
			char ch = words.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				vowel_count++;
			}else {
				other_count++;
			}
		}
		System.out.println("Count Vowel " + vowel_count);
		System.out.println("Count Other " + other_count);
	}
	
	public static void isDuplicateElement(int[] arr) {
		
		 HashSet<Integer> set = new HashSet<>();
		 
		 for(int num : arr) {
			 
			 if(set.contains(num)) {
				   System.out.println("Duplicate: " + num);
			 }
			 set.add(num);
		 }
		 System.out.println(set);
	}

	public static void main(String[] args) {
		isReversString("Munendra Singh");
		isReversStringOptimized("Munendra Singh");
		isAnagram("aabb", "baba");
		isAnagramOptimized("aasswwqq", "ssaaqqww");
		isArmstrong(153);
		isCountVowels("asdeeee");
		int[] arr = {1,2,3,4,4,5,6,6};
		isDuplicateElement(arr);
		
	}

}
