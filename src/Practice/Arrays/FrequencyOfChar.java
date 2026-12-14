package Practice.Arrays;

public class FrequencyOfChar {
	public static void main(String[] args) {
		char[] ch = { 'j', 'a', 'b', 'c', 'c', 'b', 'c', 'd', 'f', 'h', 'a' };
		boolean[] isVisited = new boolean[ch.length];

		for (int i = 0; i < ch.length; i++) {
			if (isVisited[i]) {
				continue;
			}
			int count = 1;
			for (int j = i + 1; j < ch.length; j++) {
				if (ch[i] == ch[j]) {
					count++;
					isVisited[j] = true;
				}

			}
			System.out.println("The count of " + ch[i] + " is  " + count);
		}

	}

}
