package On;

import java.util.Arrays;

public class $274H_Index {
	public static int hIndex(int[] citations) {
		Arrays.sort(citations);
		int h = 0;
		for(int i=0; i<citations.length; i++) {
			int pageCount = citations.length - i;
			if(citations[i] >= pageCount) {
				h = pageCount;
				break;
			}
		}
		return h;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] citations = {3,0,6,1,5};
		System.out.println(hIndex(citations));
	}

}
