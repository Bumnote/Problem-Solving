import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	public static StringBuilder sb = new StringBuilder();
	public static StringTokenizer st;

	public static int n, count;
	public static String str;

	public static void main(String[] args) throws IOException {
		init();
		solve();
	}

	public static void init() throws IOException {
		n = Integer.parseInt(br.readLine());
		for (int i = 0; i < n; i++) {
			str = br.readLine();
			count = 0;
			int result = isPalindrome(str);
			sb.append(result).append(" ").append(count).append("\n");
		}
	}

	public static void solve() {
		System.out.print(sb);
	}

	public static int recursion(String s, int l, int r) {
		count++;
		if (l >= r)
			return 1;
		else if (s.charAt(l) != s.charAt(r))
			return 0;
		else
			return recursion(s, l + 1, r - 1);
	}

	public static int isPalindrome(String s) {
		return recursion(s, 0, s.length() - 1);
	}
}
