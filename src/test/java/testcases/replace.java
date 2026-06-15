package testcases;

public class replace {

	public static void main(String[] args) {
		String str = "a!b@c#";
		char[] charArray = str.toCharArray();
		for (int i = 0; i < charArray.length; i++) {
		    if (!Character.isLetterOrDigit(charArray[i])) {
		        charArray[i] = ' ';
		    }
		}
		String newStr = new String(charArray);
		System.out.println(newStr);


	}

}
