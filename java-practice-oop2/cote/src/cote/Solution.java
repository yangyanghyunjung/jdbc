package cote;


class Solution {
	public String solution(String s, String skip, int index) {
	char str[] = s.toCharArray();
	char skipArr[] = skip.toCharArray();
	
	for (int i = 0; i < str.length; ++i) {
		char alpha = str[i];
		int cur = alpha;
		
		while (index > 0) {
			Boolean bValid = true;
			cur = 97 + (cur - 97 + 1) % 24;
			for (int j = 0; j < skipArr.length; ++j) {
				if (cur == skipArr[j]) {
					bValid = false;
					break;
				}
			}
			if (bValid) {
			index--;
			str[i] = (char)cur;
			}
		
		}
	}
	
	String answer = str.toString();
	return answer;
	}
}
