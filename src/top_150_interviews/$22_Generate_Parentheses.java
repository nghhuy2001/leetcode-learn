package top_150_interviews;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class $22_Generate_Parentheses {
	public static List<String> generateParenthesis(int n) {
		List<String>  res = new ArrayList<>();
		backtrack(res, new StringBuilder(), 0, 0, n);
		return res;
	}
	
	public static void backtrack(List<String> res, StringBuilder curr, int open, int close, int n) {
		// check neu du cap ()
		if(curr.length() == 2*n) {
			res.add(curr.toString());
			return;
		};
		
		// them dau (
		if(open < n) {
			curr.append('(');
			backtrack(res, curr, open+1, close, n);
			curr.deleteCharAt(curr.length()-1); // quay lui
		}
		
		// them dau ) khi da du dau (
		if(close < open) {
			curr.append(')');
			backtrack(res, curr, open, close+1, n);
			curr.deleteCharAt(curr.length()-1);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 3;
		System.out.println(generateParenthesis(n).toString());
	}

}
